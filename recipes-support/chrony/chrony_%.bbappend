FILESEXTRAPATHS_prepend := "${THISDIR}/files:"

SRC_URI_remove = "https://download.tuxfamily.org/chrony/chrony-${PV}.tar.gz \
                  file://arm_eabi.patch \
                "
SRC_URI_prepend = " git://gitlab.com/chrony/chrony.git;protocol=https;branch=master;tag=3.2 "

S = "${WORKDIR}/git"