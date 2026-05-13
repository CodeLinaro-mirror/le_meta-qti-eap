FILESEXTRAPATHS_prepend := "${THISDIR}/files:"

SRC_URI_remove = "https://download.tuxfamily.org/chrony/chrony-${PV}.tar.gz"
SRC_URI_prepend = " https://chrony-project.org/releases/chrony-${PV}.tar.gz "

SRC_URI += "file://chrony-pps.conf"

do_install_append() {
    if [ ${@bb.utils.contains('MACHINE_FEATURES', 'pps', 'True', 'False', d)} = True ]; then
        rm ${D}${sysconfdir}/chrony.conf
        install -m 0644 ${WORKDIR}/chrony-pps.conf ${D}${sysconfdir}/chrony.conf
    fi
}
