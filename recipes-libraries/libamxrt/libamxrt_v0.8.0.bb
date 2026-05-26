FILESEXTRAPATHS:prepend := "${THISDIR}/files:"
SRC_URI = "git://gitlab.com/prpl-foundation/components/ambiorix/libraries/libamxrt.git;protocol=https;nobranch=1"

SRC_URI:append += " file://0001-libamxrt-rbus-auto-detect.patch"

SRCREV = "965ab4ec569247527e8a21f8c4de49d7aa2d5eb5"

S = "${WORKDIR}/git"
inherit pkgconfig config-ambiorix

SUMMARY = "Common patterns implementation"
LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=f8eaa5ae328592b1346db42ce2936d90"

COMPONENT = "libamxrt"

DEPENDS += "libamxc libamxp libamxd libamxb libamxo libamxj libcap-ng libevent"
RDEPENDS_${PN} += "libamxc libamxp libamxd libamxb libamxo libamxj libcap-ng libevent"

FILES_${PN}-dev += "${INCLUDEDIR}/amxrt/*.h"
FILES_${PN} += "${LIBDIR}/${COMPONENT}${SOLIBS}"
FILES_${PN}-dev += "${LIBDIR}/${COMPONENT}${SOLIBSDEV}"

