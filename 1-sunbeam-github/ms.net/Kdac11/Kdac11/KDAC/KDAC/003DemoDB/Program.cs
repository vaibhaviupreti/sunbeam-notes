using Microsoft.Data.SqlClient;
using System.Data;

namespace _003DemoDB
{
    internal class Program
    {
        static void Main(string[] args)
        {
            #region Create | Write Data Table 
            //DataTable table1 = new DataTable("Emp");

            //DataColumn column1 = new DataColumn("No", typeof(int));
            //DataColumn column2 = new DataColumn("Name", typeof(string));
            //DataColumn column3 = new DataColumn("Address", typeof(string));

            //table1.Columns.Add(column1);
            //table1.Columns.Add(column2);
            //table1.Columns.Add(column3);


            //table1.PrimaryKey = new DataColumn[] { column1 };

            //DataRow row1 = table1.NewRow();
            //row1["No"] = 1;
            //row1["Name"] = "Jayesh";
            //row1["Address"] = "Pune";

            //DataRow row2 = table1.NewRow();
            //row2["No"] = 2;
            //row2["Name"] = "Mohit";
            //row2["Address"] = "Kanpur";

            //DataRow row3 = table1.NewRow();
            ////row3["No"] = null;  //null is not allowed
            ////row3["No"] = 2;  //duplicate value is not allowed
            //row3["No"] = 3;
            //row3["Name"] = "Sujit";
            //row3["Address"] = "Chennai";


            //table1.Rows.Add(row1);
            //table1.Rows.Add(row2);
            //table1.Rows.Add(row3);

            //FileStream fileStream1 =
            //    new FileStream("D:\\KDAC_Demos\\testData.xml", FileMode.OpenOrCreate, FileAccess.Write);

            //FileStream fileStream2 =
            //    new FileStream("D:\\KDAC_Demos\\testSchema.xml", FileMode.OpenOrCreate, FileAccess.Write);

            //table1.WriteXml(fileStream1);
            //table1.WriteXmlSchema(fileStream2);
            #endregion

            #region Read XML | XMLSchema
            //DataTable dataTable = new DataTable();
            //dataTable.ReadXmlSchema("D:\\KDAC_Demos\\testSchema.xml");
            //dataTable.ReadXml("D:\\KDAC_Demos\\testData.xml");
            #endregion

            #region DataTable + SQL Data
            //DataTable table1 = new DataTable("Emp");

            //DataColumn column1 = new DataColumn("No", typeof(int));
            //DataColumn column2 = new DataColumn("Name", typeof(string));
            //DataColumn column3 = new DataColumn("Address", typeof(string));

            //table1.Columns.Add(column1);
            //table1.Columns.Add(column2);
            //table1.Columns.Add(column3);


            //table1.PrimaryKey = new DataColumn[] { column1 };

            //string constr = "Data Source=(LocalDB)\\MSSQLLocalDB;Initial Catalog=KDACDB;Integrated Security=True";

            //SqlConnection con = new SqlConnection(constr);
            //SqlCommand cmd = new SqlCommand("select * from Emp", con);

            //con.Open();

            //SqlDataReader reader = cmd.ExecuteReader();
            //while (reader.Read())
            //{
            //    DataRow row = table1.NewRow();
            //    row["No"] = Convert.ToInt32(reader["No"]) ;
            //    row["Name"] = reader["Name"].ToString();
            //    row["Address"] = reader["Address"].ToString();

            //    table1.Rows.Add(row);
            //}

            //con.Close();


            //DataRow row1 = table1.NewRow();
            //row1["No"] = 99;
            //row1["Name"] = "Amitabh";
            //row1["Address"] = "Mumbai";

            //table1.Rows.Add(row1);
            #endregion

            #region Perform CRUD Ops using Disconnected Architecture
            //string constr = "Data Source=(LocalDB)\\MSSQLLocalDB;Initial Catalog=KDACDB;Integrated Security=True";

            //DataSet ds = new DataSet();

            //SqlConnection connection = new SqlConnection(constr);

            //SqlDataAdapter da =
            //    new SqlDataAdapter("select * from Emp", connection);

            //da.MissingSchemaAction = MissingSchemaAction.AddWithKey;

            //SqlCommandBuilder cmb = 

            //    new SqlCommandBuilder(da);

            //da.Fill(ds, "Emp");

            #region Insert Row 
            //DataRow row = ds.Tables["Emp"].NewRow();
            //row["Name"] = "Lokesh";
            //row["Address"] = "Jaipur";

            //ds.Tables["Emp"].Rows.Add(row);

            //da.Update(ds, "Emp");
            #endregion

            #region Update Row

            //DataRow row = ds.Tables["Emp"].Rows.Find(9);
            //row["Name"] = "Lokeshwar";
            //row["Address"] = "Udaipur";

            //da.Update(ds, "Emp");
            #endregion

            #region Delete Row

            //DataRow row = ds.Tables["Emp"].Rows.Find(9);
            //row.Delete();

            //da.Update(ds, "Emp");
            #endregion
            #endregion
        }
    }
}
