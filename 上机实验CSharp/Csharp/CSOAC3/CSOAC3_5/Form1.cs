using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;

namespace CSOAC3_5
{
    public partial class Form1 : Form
    {
        int a;
        int b;
        public Form1()
        {
            InitializeComponent();
        }

        private void listBox1_SelectedIndexChanged(object sender, EventArgs e)
        {
            a = Convert.ToInt32(listBox1.SelectedItem);
        }
        private void listBox2_SelectedIndexChanged_1(object sender, EventArgs e)
        {
            b = Convert.ToInt16(listBox2.SelectedItem);
        }

        private void button1_Click(object sender, EventArgs e)
        {
            listBox3.Items.Add(a + "*" + b + "=" + a * b);
        }
    }
}
