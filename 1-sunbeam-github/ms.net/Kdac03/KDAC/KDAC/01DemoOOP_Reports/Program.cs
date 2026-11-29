namespace _01DemoOOP_Reports
{
    public class Program
    {
        static void Main(string[] args)
        {
            ReportFactory factory = new ReportFactory();
            Console.WriteLine("1: PDF, 2: DOCX, 3: TXT");

            int choice = Convert.ToInt32(Console.ReadLine());

            Report report = factory.GetReport(choice);
           

            report.GenerateReport();

            Console.ReadLine();
        }
      
    }

    public abstract class Report
    {
        protected abstract void Create();
        protected abstract void Validate();
        protected abstract void Parse();
        protected abstract void Save();

        public virtual void GenerateReport()
        {
            Create();
            Validate();
            Parse();
            Save();
        }
    }

    public abstract class SpecialReport: Report
    {
        protected abstract void ReValidate();
        public override void GenerateReport()
        {
            Create();
            Validate();
            ReValidate();
            Parse();
            Save();
        }
    }

    public class PDFReport : Report
    {
        protected override void Create()
        {
            Console.WriteLine("PDF Report Created");
        }
        protected override void Validate()
        {
            Console.WriteLine("PDF Report Validated");
        }
        protected override void Parse()
        {
            Console.WriteLine("PDF Report Parsed");
        }
        protected override void Save()
        {
            Console.WriteLine("PDF Report Saved");
        }

    }

    public class DOCXReport : Report
    {
        protected override void Create()
        {
            Console.WriteLine("DOCX Report Created");
        }

        protected override void Parse()
        {
            Console.WriteLine("DOCX Report Parsed");
        }

        protected override void Save()
        {
            Console.WriteLine("DOCX Report Saved");
        }

        protected override void Validate()
        {
            Console.WriteLine("DOCX Report Validated");
        }
    }

    public class TXTReport : SpecialReport
    {
        protected override void Create()
        {
            Console.WriteLine("TXT Report Created");
        }
        protected override void Parse()
        {
            Console.WriteLine("TXT Report Parsed");
        }
        protected override void Save()
        {
            Console.WriteLine("TXT Report Saved");
        }
        protected override void Validate()
        {
            Console.WriteLine("TXT Report Validated");
        }
        protected override void ReValidate()
        {
            Console.WriteLine("TXT Report Re-Validated");
        }

     
    }

    public class ReportFactory
    {
        public Report GetReport(int choice)
        {
            if (choice == 1)
            {
                return new PDFReport();
            }
            else if (choice == 2)
            {
                return new DOCXReport();
            }
            else
            { return new TXTReport(); }
        }
    }
}
