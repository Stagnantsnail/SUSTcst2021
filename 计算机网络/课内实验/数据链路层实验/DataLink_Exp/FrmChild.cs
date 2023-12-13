using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Text;
using System.Windows.Forms;
using DataLink_Exp;

namespace DataLink_Exp
{
    public partial class ChildForm : Form
    {

        public ChildForm()
        {
            InitializeComponent();
        }

        private void rtxBox_KeyDown(object sender, KeyEventArgs e)
        {
            if ( e.Control && (e.KeyCode == Keys.T))  //按下<Ctrl>+<T>开始发送
                if (this.Name == "SendWindow")
                {
                    MainForm.Send(rtxBox.Text + "\n");

                    rtxBox.Clear();
                }
        }


        private void ChildForm_Load(object sender, EventArgs e)
        {

            this.ControlBox = false;
        }

    }
}