SUMMARY = "Logging service to capture diag logs over TCP IP"
DESCRIPTION = "A Diag TCP server that receives diagnostic logs from MDM and stores them to disk."
LICENSE = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta-qti-auto/files/common-licenses/\
BSD-3-Clause-Clear;md5=63ab22bf9dd477e3a87ce5ed7724bbe5"

inherit pkgconfig qprebuilt cmake

FILESPATH        =+ "${WORKSPACE}:"
SRC_URI = "file://vendor/qcom/opensource/eap-qti-apps/diag-tcp-logging"
SRC_URI += "file://diag-tcp-logging.service"
S = "${WORKDIR}/vendor/qcom/opensource/eap-qti-apps/diag-tcp-logging"

DIAG_TCP_LOGGING ?= "0"
PACKAGE_ARCH    ?= "${MACHINE_ARCH}"

do_install_append() {
    #Install diag-tcp-logging service
    install -d ${D}/${systemd_system_unitdir}/multi-user.target.wants
    install -m 0644 ${WORKDIR}/diag-tcp-logging.service ${D}/${systemd_system_unitdir}/diag-tcp-logging.service
    if [ "${DIAG_TCP_LOGGING}" == "1" ]; then
        ln -sf ${systemd_system_unitdir}/diag-tcp-logging.service ${D}/${systemd_system_unitdir}/multi-user.target.wants/diag-tcp-logging.service
    fi
}
FILES_${PN} += "${systemd_system_unitdir}"
