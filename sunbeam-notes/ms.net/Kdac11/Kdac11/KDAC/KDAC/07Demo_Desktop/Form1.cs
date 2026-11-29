using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;

namespace _07Demo_Desktop
{
    public partial class Form1 : Form
    {
        public Form1()
        {
            InitializeComponent();
            //Button button1 = new Button();
            //button1.Text = "Click Me";

            //EventHandler pointer = new EventHandler(DBCode);

            //button1.Click += pointer;

            ////pointer(null, null)

            //this.Controls.Add(button1);
        }

        private void button1_Click(object sender, EventArgs e)
        {
            MessageBox.Show("DB Code Executed");
        }

        private void Form1_Load(object sender, EventArgs e)
        {
            // TODO: This line of code loads data into the 'workshopDataSet.Emp' table. You can move, or remove it, as needed.
            this.empTableAdapter.Fill(this.workshopDataSet.Emp);

        }

        //public void DBCode(object sender, EventArgs e)
        //{
        //    MessageBox.Show("DB Code Executed");
        //}
    }
}
