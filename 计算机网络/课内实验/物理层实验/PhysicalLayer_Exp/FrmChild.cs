using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Text;
using System.Windows.Forms;
using PHL_Experiment;

namespace PHL_Experiment
{
    public partial class ChildForm : Form
    {

        public ChildForm()
        {
            InitializeComponent();
        }

        private void rtxBox_KeyDown(object sender, KeyEventArgs e)
        {
            if ( e.Control && (e.KeyCode == Keys.Enter))  //°´ÏÂCtrl+Enter
                if (this.Name == "SendWindow")
                {
                    MainForm.Send(rtxBox.Text + "\r\n");

                    rtxBox.Clear();
                }
        }


        private void ChildForm_Load(object sender, EventArgs e)
        {

            this.ControlBox = false;
        }

    }
}