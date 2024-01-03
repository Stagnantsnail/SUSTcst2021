cmd_/home/sun/exp/e5/Module.symvers := sed 's/\.ko$$/\.o/' /home/sun/exp/e5/modules.order | scripts/mod/modpost -m -a  -o /home/sun/exp/e5/Module.symvers -e -i Module.symvers   -T -
