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
            Button button1 = new Button();
            button1.Text = "Click Me";

            EventHandler pointer = new EventHandler(DBCode);

            button1.Click += pointer;

            //pointer(null, null)

            //this.Controls.Add(button1);
        }

        public void DBCode(object sender, EventArgs e)
        {
            MessageBox.Show("DB Code Executed");
        }
    }
}
