FILESEXTRAPATHS_prepend := "${THISDIR}/files:"

SRC_URI_remove = "https://download.tuxfamily.org/chrony/chrony-${PV}.tar.gz \
                  file://arm_eabi.patch \
                "
SRC_URI_prepend = " git://gitlab.com/chrony/chrony.git;protocol=https;branch=master;tag=3.2 "

S = "${WORKDIR}/git"

SRC_URI += "file://chrony-pps.conf"

do_install_append() {
    if [ ${@bb.utils.contains('MACHINE_FEATURES', 'pps', 'True', 'False', d)} = True ]; then
        rm ${D}${sysconfdir}/chrony.conf
        install -m 0644 ${WORKDIR}/chrony-pps.conf ${D}${sysconfdir}/chrony.conf
    fi
}
