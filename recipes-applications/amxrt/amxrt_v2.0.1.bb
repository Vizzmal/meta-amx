

SRC_URI = "git://gitlab.com/prpl-foundation/components/ambiorix/applications/amxrt.git;protocol=https;nobranch=1"
SRCREV = "v2.0.1"
S = "${WORKDIR}/git"
inherit pkgconfig config-ambiorix

SUMMARY = "Data model runtime"
LICENSE += "SAH & BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=6985054d3f2d7dbde00e278406c8cda2"

COMPONENT = "amxrt"


DEPENDS += "libamxc"
DEPENDS += "libamxb"
DEPENDS += "libamxd"
DEPENDS += "libamxj"
DEPENDS += "libamxp"
DEPENDS += "libamxo"
DEPENDS += "libamxrt"
DEPENDS += "libevent"
DEPENDS += "yajl"

RDEPENDS_${PN} += "libamxc"
RDEPENDS_${PN} += "libamxb"
RDEPENDS_${PN} += "libamxd"
RDEPENDS_${PN} += "libamxj"
RDEPENDS_${PN} += "libamxp"
RDEPENDS_${PN} += "libamxo"
RDEPENDS_${PN} += "libamxrt"
RDEPENDS_${PN} += "libevent"
RDEPENDS_${PN} += "yajl"

FILES_${PN} += "${BINDIR}/${COMPONENT}"
