using System.Reflection;
using _001Attributes;

namespace _003ORM
{
    internal class Program
    {
        static void Main(string[] args)
        {
            //D:\KDAC_Demos\KDAC\002POCOs\bin\Debug\net8.0\002POCOs.dll
            Console.WriteLine("Enter POCO Library Path");
            string path = Console.ReadLine();

            Assembly assembly = Assembly.LoadFrom(path);

            Type[] allTypes = assembly.GetTypes();

            string queryText = "";

            foreach (Type type in allTypes)
            {
                IEnumerable<Attribute> allAttributesOnType =
                     type.GetCustomAttributes();

                foreach (Attribute attribute in allAttributesOnType)
                {
                    if (attribute is Table)
                    {
                        Table tableInfo = (Table)attribute;
                        queryText = queryText + 
                                "create table " + tableInfo.TableName;
                        break;
                    }
                }

                PropertyInfo[] allProps = type.GetProperties();

                queryText = queryText + "( ";

                foreach (PropertyInfo property in allProps)
                {
                    IEnumerable<Attribute> allAttributesOnProperty =
                        property.GetCustomAttributes();

                    foreach (Attribute attributeOnProperty in 
                                            allAttributesOnProperty)
                    {
                        if (attributeOnProperty is Column)
                        {
                            Column columnInfo = (Column)attributeOnProperty;
                            queryText = queryText + columnInfo.ColumnName;
                            queryText = queryText +  " ";
                            queryText = queryText + columnInfo.ColumnType;
                            queryText = queryText + ",";
                            break;
                        }
                    }
                }
                queryText = queryText.TrimEnd(',');
                queryText = queryText + " );";
            }

            FileStream fileStream = null;

            //string queryFilePath = "D:\\KDAC_Demos\\query.txt";
            string queryFilePath = "D:\\KDAC_Demos\\query.sql";
            if (File.Exists(queryFilePath))
            {
                fileStream = new FileStream(queryFilePath, 
                    FileMode.Append, FileAccess.Write);        
            }
            else
            {
                fileStream = new FileStream(queryFilePath,
                   FileMode.Create, FileAccess.Write);
            }

            StreamWriter writer = new StreamWriter(fileStream);
            writer.WriteLine(queryText);
            writer.Close();
            fileStream.Close();
            Console.WriteLine("Check generated queries here: " +
                queryFilePath);
            Console.ReadLine();
        }
    }
}
