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
    public partial class Form2 : Form
    {
        public Form2()
        {
            this.button1 = new System.Windows.Forms.Button();
            InitializeComponent();
          

            //this.button1.Click += new System.EventHandler(this.ok_Click);

            //this.button1.Click += delegate (object sender, EventArgs e)
            //                        {
            //                            MessageBox.Show("hiiiiiiiiiiiiiiii");
            //                        };


            this.button1.Click += (sender, e)=>
            {
                MessageBox.Show("hiiiiiiiiiiiiiiii");
            };
        }

        

        //private void ok_Click(object sender, EventArgs e)
        //{
        //    MessageBox.Show("hi");
        //}
    }
}
