using _001Attributes;

namespace _002POCOs
{

    [Table(TableName = "Employee")]
    public class Emp
    {

        private int _No;
		private string _Name;
		private string _Address;

        [Column(ColumnName = "Address", ColumnType = "varchar(50)")]
        public string Address
		{
			get { return _Address; }
			set { _Address = value; }
		}

        [Column(ColumnName = "Name", ColumnType = "varchar(50)")]
        public string Name
		{
			get { return _Name; }
			set { _Name = value; }
		}

		[Column(ColumnName = "No", ColumnType ="int")]
		public int No
		{
			get { return _No; }
			set { _No = value; }
		}

	}

	[Table(TableName ="Books")]
	public class Book
	{
		private string _Title;

		[Column(ColumnName = "Title", ColumnType =  "varchar(30)")]
		public string Title
		{
			get { return _Title; }
			set { _Title = value; }
		}

        private int _ISBN;

        [Column(ColumnName = "ISBN", ColumnType = "int")]
        public int ISBN
        {
            get { return _ISBN; }
            set { _ISBN = value; }
        }

    }
}
