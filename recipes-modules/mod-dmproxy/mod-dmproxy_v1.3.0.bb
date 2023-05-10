
SUMMARY = "Module Data Model Proxy"
SRC_URI = "git://gitlab.com/prpl-foundation/components/core/modules/mod-dmproxy;protocol=https;nobranch=1"
SRCREV = "v1.3.0"
S = "${WORKDIR}/git"
inherit pkgconfig config-ambiorix

LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=6985054d3f2d7dbde00e278406c8cda2"

COMPONENT = "mod-dmproxy"

DEPENDS += "libamxc"
DEPENDS += "libamxb"
DEPENDS += "libamxp"
DEPENDS += "libamxo"
DEPENDS += "libamxd"


RDEPENDS_${PN} += "libamxc"
RDEPENDS_${PN} += "libamxb"
RDEPENDS_${PN} += "libamxp"
RDEPENDS_${PN} += "libamxo"
RDEPENDS_${PN} += "libamxd"

FILES_${PN} += "${libdir}/amx/modules/${COMPONENT}.so"
