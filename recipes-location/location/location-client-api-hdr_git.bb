inherit autotools-brokensep pkgconfig
require common-location-defines.inc

DESCRIPTION = "Location client api hdr"
PR = "r1"

LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/${LICENSE};md5=550794465ba0ec5312d6919e203a55f9"

FILESPATH =+ "${WORKSPACE}:"

PACKAGE_ARCH    ?= "${MACHINE_ARCH}"
SRC_URI          = "file://${@d.getVar('SRC_DIR', True).replace('${WORKSPACE}/', '')}"
SRC_DIR = "${WORKSPACE}/vendor/qcom/opensource/location/client_api/inc"
S = "${WORKDIR}/vendor/qcom/opensource/location/client_api/inc"

do_configure[noexec] = "1"
do_compile[noexec] = "1"

do_install() {
    install -d ${D}${includedir}
    install -m 644 ${S}/*.h ${D}${includedir}
}
