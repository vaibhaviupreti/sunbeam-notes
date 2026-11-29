# Demo01

### Refer code in following Sequence

1.  Walk Through with default Files

    - index.html
    - main.jsx (Remove CSS) - Only Keep `<div><App/></div>`.
    - App.jsx (Remove CSS and Other code) - Only Keep `<h1>Hello World</h1>`.

2.  Component Reusability

    - Create new component `<ReactInfo/>`.
    - Reuse this component in App component (twice or more :)).

3.  JSX Basic syntax `{...}`

    - Create new component `<Person>`.
    - Display person info in `<div>` or JSX fragment `<>...</>`.
    - Render it from main.jsx (instead of `<App/>`).

4.  JSX List Rendering

    - Create new component `<Heros>`.
    - Use array.map() to return Hero info in `<div>` tags.
    - Render `<Heros/>` from main.jsx

5.  JSX List Rendering (as Table)

    - Create new component `<BookTable>`
    - Use `<table>` to create table and array.map() to return Book info in `<tr>` tags.
    - Render `<BookTable/>` from main.jsx

6.  JSX Styling

    - Create new component `<PersonStyled>`
    - Use various styling methods.

      - Inline styling as style object. `{{...}}`
      - Inline styling with styles object for more readability. `{styles.name}`
      - Styling with external CSS. Create `personstyled.css` and import using import statement in Person component.

    - Render `<PersonStyled/>` from main.jsx

7.  React Component Props.

    - Create new component `<Book>`
    - Book component accept info from its parent in one of the following way
      - `props` object.
      - `props` object and then destructure it
      - use destructured props as function arg.
    - Render multiple Books from main.jsx. Pass props as element attributes.

8.  React Component List Rendering (Parent - Child).

    - Create new component `<BookGallary>`
    - Hard-code array of books in the component.
    - Render all the books using `<Book .../>` component.

9.  Assignment:
    - Display Book Image in Book component (Visual should look like your I-card).
