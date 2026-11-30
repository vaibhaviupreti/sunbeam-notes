// Builds the interview book from src/*.txt.
//   node build.js            -> Java-Interview-450.html and .pdf
//   node build.js --verify   -> also compiles and runs every snippet question and checks its answer
const fs = require('fs'), path = require('path'), os = require('os'), { execFileSync, spawnSync } = require('child_process');
const here = __dirname, srcDir = path.join(here, 'src');
const NAME = 'Java-Interview-450';
const REPO = 'https://github.com/vaibhaviupreti/sunbeam-notes/blob/main/';
const refs = JSON.parse(fs.readFileSync(path.join(here, 'refs.json'), 'utf8'));
const links = JSON.parse(fs.readFileSync(path.join(here, 'links.json'), 'utf8'));
const TYPES = { mcq: 'MCQ', word: 'One word', line: 'One liner', desc: 'Descriptive', snippet: 'Code snippet', scenario: 'Scenario' };
const errors = [];

// ---------- parsing ----------
function parseFile(file) {
  const lines = fs.readFileSync(path.join(srcDir, file), 'utf8').replace(/\r/g, '').split('\n');
  const section = { file, title: lines[0].replace(/^#\s*/, ''), qs: [] };
  let cur = null, fence = false;
  for (let i = 1; i < lines.length; i++) {
    const l = lines[i];
    if (!fence && l.startsWith('@@ ')) {
      const [type, ref = '', flag = ''] = l.slice(3).split('|').map(s => s.trim());
      cur = { type, refs: ref.split(',').map(s => s.trim()).filter(Boolean), hot: flag === 'hot', q: [], opts: [], ans: [], ex: [], at: `${file}:${i + 1}` };
      section.qs.push(cur); continue;
    }
    if (!cur) continue;
    if (l.startsWith('```')) fence = !fence;
    if (!fence && cur.type === 'mcq' && !cur.ex.length && /^[*-] /.test(l) && !cur.ans.length) { cur.opts.push({ ok: l[0] === '*', t: l.slice(2) }); continue; }
    if (!fence && !cur.ex.length && /^=( |$)/.test(l)) { cur.ans.push(l.slice(2)); continue; }
    const answered = cur.ans.length || (cur.type === 'mcq' && cur.opts.length);
    // descriptive answers start after a line containing only "~"
    if (!fence && l === '~') { cur.sep = true; continue; }
    (cur.sep || answered ? cur.ex : cur.q).push(l);
  }
  for (const q of section.qs) {
    if (!TYPES[q.type]) errors.push(`${q.at} unknown type "${q.type}"`);
    if (!q.q.join('').trim()) errors.push(`${q.at} empty question`);
    if (q.type === 'mcq' && (q.opts.length < 3 || q.opts.filter(o => o.ok).length !== 1)) errors.push(`${q.at} MCQ needs 3+ options and exactly one "*"`);
    if (q.type === 'mcq' && !q.ex.join('').trim()) errors.push(`${q.at} MCQ needs an explanation`);
    if (['word', 'line', 'snippet'].includes(q.type) && !q.ans.length) errors.push(`${q.at} missing "= answer"`);
    if (['desc', 'scenario'].includes(q.type) && !q.ex.join('').trim()) errors.push(`${q.at} missing answer after "~"`);
    if (!q.refs.length) errors.push(`${q.at} no study reference`);
    for (const r of q.refs) if (!refs[r] && !links[r]) errors.push(`${q.at} unknown reference "${r}"`);
  }
  return section;
}

// ---------- snippet verification ----------
function javaSource(code) {
  const head = 'import java.util.*;\nimport java.util.function.*;\nimport java.util.stream.*;\nimport java.util.concurrent.*;\nimport java.util.concurrent.atomic.*;\nimport java.io.*;\n';
  // a snippet that shows main() without a class gets wrapped in one
  if (/static\s+void\s+main/.test(code)) return head + (/^\s*(?:public\s+|final\s+)*class\s+\w+/m.test(code) ? code : `public class Main {\n${code}}\n`);
  // text above a "//---" line = top level declarations, below = body of main
  const parts = code.split(/^\/\/---.*$/m);
  const [decl, body] = parts.length > 1 ? parts : ['', code];
  return `${head}public class Main {\n public static void main(String[] args) throws Exception {\n${body}\n }\n}\n${decl}\n`;
}
function verify(sections) {
  const base = fs.mkdtempSync(path.join(os.tmpdir(), 'snip-'));
  let n = 0, ok = 0;
  for (const s of sections) for (const q of s.qs) {
    if (q.type !== 'snippet') continue;
    const m = q.q.join('\n').match(/```java\n([\s\S]*?)```/);
    if (!m) { errors.push(`${q.at} snippet has no java block`); continue; }
    const dir = path.join(base, 'q' + (++n)); fs.mkdirSync(dir);
    const src = javaSource(m[1]);
    const main = (src.match(/(?:class|record|interface)\s+(\w+)(?=[\s\S]*?static\s+void\s+main)/) || [, 'Main'])[1];
    const pub = (src.match(/public\s+(?:final\s+)?class\s+(\w+)/) || [])[1];
    const file = path.join(dir, (pub || main) + '.java');
    fs.writeFileSync(file, src);
    const c = spawnSync('javac', ['-d', dir, file], { encoding: 'utf8' });
    const expect = q.ans.map(x => x.trim()).filter((x, i, a) => x || i < a.length - 1);
    let good, got;
    if (expect[0] === 'Compilation error') { good = c.status !== 0; got = good ? '' : 'compiled fine'; }
    else if (c.status !== 0) { good = false; got = c.stderr; }
    else {
      const r = spawnSync('java', ['-cp', dir, pub || main], { encoding: 'utf8', timeout: 20000 });
      const out = (r.stdout || '').replace(/\r/g, '').trimEnd().split('\n').map(x => x.trim()).join('\n');
      const thr = (expect.at(-1) || '').match(/^throws (\w+)/);
      const want = (thr ? expect.slice(0, -1) : expect).join('\n').trimEnd();
      good = out === want && (thr ? (r.stderr || '').includes(thr[1]) : r.status === 0);
      got = out + (r.status ? '\n' + (r.stderr || '').split('\n')[0] : '');
    }
    if (good) ok++; else errors.push(`${q.at} SNIPPET MISMATCH\n  expected: ${JSON.stringify(expect)}\n  got: ${JSON.stringify(got.slice(0, 300))}`);
  }
  fs.rmSync(base, { recursive: true, force: true });
  console.log(`snippets verified: ${ok}/${n}`);
}

// ---------- rendering ----------
const esc = s => s.replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/>/g, '&gt;');
function inline(s) {
  const codes = [];
  s = s.replace(/`([^`]+)`/g, (_, c) => { codes.push(esc(c)); return `\u0001${codes.length - 1}\u0001`; });
  s = esc(s).replace(/\*\*([^*]+)\*\*/g, '<b>$1</b>').replace(/\[([^\]]+)\]\((https?:[^)\s]+)\)/g, '<a href="$2">$1</a>');
  return s.replace(/\u0001(\d+)\u0001/g, (_, i) => `<code>${codes[i]}</code>`);
}
function md(lines) {
  let html = '', i = 0;
  while (i < lines.length) {
    const l = lines[i];
    if (l.startsWith('```')) { const code = []; i++; while (i < lines.length && !lines[i].startsWith('```')) code.push(lines[i++]); i++; html += `<pre>${esc(code.filter(x => !x.startsWith('//---')).join('\n'))}</pre>`; }
    else if (/^#{2,3} /.test(l)) { const h = l.indexOf(' '); html += `<h${h + 1}>${inline(l.slice(h + 1))}</h${h + 1}>`; i++; }
    else if (/^\s*- /.test(l)) { html += '<ul>'; while (i < lines.length && /^\s*- /.test(lines[i])) html += `<li>${inline(lines[i++].replace(/^\s*- /, ''))}</li>`; html += '</ul>'; }
    else if (/^\d+\. /.test(l)) { html += '<ol>'; while (i < lines.length && /^\d+\. /.test(lines[i])) html += `<li>${inline(lines[i++].replace(/^\d+\. /, ''))}</li>`; html += '</ol>'; }
    else if (l.startsWith('|')) {
      const rows = []; while (i < lines.length && lines[i].startsWith('|')) rows.push(lines[i++].replace(/^\||\|\s*$/g, '').split(/(?<!\\)\|/).map(c => c.trim().replace(/\\\|/g, '|')));
      const body = rows.filter(r => !r.every(c => /^:?-+:?$/.test(c)));
      html += '<table>' + body.map((r, j) => '<tr>' + r.map(c => j ? `<td>${inline(c)}</td>` : `<th>${inline(c)}</th>`).join('') + '</tr>').join('') + '</table>';
    }
    else if (!l.trim()) i++;
    else { const p = []; while (i < lines.length && lines[i].trim() && !/^(```|\||\s*- |\d+\. |#{2,3} )/.test(lines[i])) p.push(lines[i++]); html += `<p>${p.map(inline).join('<br>')}</p>`; }
  }
  return html;
}
// deterministic shuffle so the correct option moves around but stays stable between builds
function shuffle(arr, seed) { const a = arr.slice(); let s = seed * 2654435761 >>> 0; for (let i = a.length - 1; i > 0; i--) { s = (Math.imul(s, 1664525) + 1013904223) >>> 0; const j = (s >>> 16) % (i + 1);[a[i], a[j]] = [a[j], a[i]]; } return a; }
function refHtml(keys) {
  return keys.map(k => {
    if (links[k]) return `<span class="ext">Web: <a href="${links[k].u}">${esc(links[k].t)}</a></span>`;
    const r = refs[k]; if (!r) return '';
    return `<span>Notes: <a href="${REPO + r.f.split('/').map(encodeURIComponent).join('/')}">${esc(r.f)}</a>${r.p ? ` (p. ${r.p})` : ''}</span>`;
  }).join('');
}
function renderQ(q, n) {
  let body = md(q.q), ans = '';
  if (q.type === 'mcq') {
    const o = shuffle(q.opts, n), L = 'ABCDEF';
    body += '<ol class="opts">' + o.map((x, i) => `<li><b>${L[i]})</b> ${inline(x.t)}</li>`).join('') + '</ol>';
    const c = o.findIndex(x => x.ok);
    ans = `<p class="key">${L[c]}) ${inline(o[c].t)}</p>`;
  } else if (q.type === 'snippet') {
    const compact = q.ans.join('\n');
    ans = q.ans.length > 1 ? `<pre class="out">${esc(compact)}</pre>` : `<p class="key"><code>${esc(compact)}</code></p>`;
  } else if (q.ans.length) ans = `<p class="key">${inline(q.ans.join(' '))}</p>`;
  return `<article id="q${n}"><div class="q"><div class="meta"><span class="num">Q${n}</span><span class="type t-${q.type}">${TYPES[q.type]}</span>${q.hot ? '<span class="hot">★ Frequently asked</span>' : ''}</div>${body}</div><div class="a"><div class="lbl">Answer</div>${ans}${md(q.ex)}<div class="ref">${refHtml(q.refs)}</div></div></article>`;
}

// ---------- main ----------
const files = fs.readdirSync(srcDir).filter(f => f.endsWith('.txt')).sort();
const sections = files.map(parseFile);
let n = 0, toc = '', body = '';
const counts = {};
sections.forEach((s, si) => {
  const first = n + 1;
  let html = '';
  for (const q of s.qs) { html += renderQ(q, ++n); counts[q.type] = (counts[q.type] || 0) + 1; }
  toc += `<tr><td>${si + 1}</td><td><a href="#s${si}">${esc(s.title)}</a></td><td>Q${first} – Q${n}</td><td>${s.qs.length}</td></tr>`;
  body += `<section id="s${si}"><h1><small>Part ${si + 1}</small>${esc(s.title)}</h1>${html}</section>`;
});
const seen = new Map();
for (const s of sections) for (const q of s.qs) { const k = q.q.join(' ').replace(/\W+/g, '').toLowerCase(); if (q.type !== 'snippet') { if (seen.has(k)) errors.push(`${q.at} duplicate of ${seen.get(k)}`); seen.set(k, q.at); } }
console.log(`questions: ${n}`, counts);
sections.forEach(s => console.log(String(s.qs.length).padStart(4), s.file));
if (process.argv.includes('--verify')) verify(sections);

const tips = md(fs.readFileSync(path.join(srcDir, 'tips.md'), 'utf8').replace(/\r/g, '').split('\n'));
const css = fs.readFileSync(path.join(here, 'style.css'), 'utf8');
const html = `<!doctype html><html lang="en"><head><meta charset="utf-8"><meta name="viewport" content="width=device-width,initial-scale=1"><title>${NAME}</title><style>${css}</style></head><body>
<header><p class="kicker">Core Java → Frameworks → Microservices</p><h1>Java Interview<br>${n} Questions &amp; Answers</h1>
<p class="sub">For developer interviews up to the 2–5 years experience level</p>
<div class="how"><b>How to use this book</b><ul><li>Read the question and answer it aloud before you look at the green box below it.</li><li>Mark the ones you miss, then open the <b>Notes</b> or <b>Web</b> link under the answer.</li><li><b>★ Frequently asked</b> marks high-priority questions. Revise these first. This is an editorial pick, not interview statistics.</li><li>Page numbers are PDF page numbers found by keyword search, so check a page or two around them.</li></ul></div>
<p class="counts">${Object.entries(counts).map(([k, v]) => `<span>${TYPES[k]}: <b>${v}</b></span>`).join('')}</p></header>
<nav><h2>Contents</h2><table><tr><th>#</th><th>Topic</th><th>Questions</th><th>Count</th></tr>${toc}<tr><td></td><td><a href="#tips">Tips and tricks</a></td><td></td><td></td></tr></table></nav>
${body}<section id="tips"><h1><small>Last part</small>Tips and tricks</h1><div class="tips">${tips}</div></section></body></html>`;
const htmlPath = path.join(here, NAME + '.html');
fs.writeFileSync(htmlPath, html);

if (errors.length) { console.log(`\n${errors.length} problem(s):\n` + errors.join('\n')); process.exitCode = 1; }
if (process.argv.includes('--no-pdf')) return;
const browser = ['C:/Program Files/Google/Chrome/Application/chrome.exe', 'C:/Program Files (x86)/Microsoft/Edge/Application/msedge.exe', 'C:/Program Files/Microsoft/Edge/Application/msedge.exe'].find(fs.existsSync) || process.env.BROWSER;
if (!browser) { console.log('No Chrome/Edge found: open the HTML and print it to PDF.'); return; }
const pdf = path.join(here, NAME + '.pdf');
const profile = fs.mkdtempSync(path.join(os.tmpdir(), 'pdf-'));
execFileSync(browser, ['--headless=new', '--disable-gpu', '--no-pdf-header-footer', `--user-data-dir=${profile}`, `--print-to-pdf=${pdf}`, 'file:///' + htmlPath.replace(/\\/g, '/')], { stdio: 'ignore', timeout: 240000 });
try { fs.rmSync(profile, { recursive: true, force: true }); } catch { }
console.log('PDF written:', pdf, (fs.statSync(pdf).size / 1048576).toFixed(1) + ' MB');
