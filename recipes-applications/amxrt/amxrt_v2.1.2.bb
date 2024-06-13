SRC_URI = "git://gitlab.com/prpl-foundation/components/ambiorix/applications/amxrt.git;protocol=https;nobranch=1"

SRCREV = "v2.1.2"
SRCREV_kirkstone = "a18d91f9fce8ef91d27dac4f7a177ecc9e4beed4"
S = "${WORKDIR}/git"
inherit pkgconfig config-ambiorix

SUMMARY = "Data model runtime"
LICENSE += "SAH & BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=6985054d3f2d7dbde00e278406c8cda2"

COMPONENT = "amxrt"

DEPENDS += "libamxc libamxb libamxd libamxj libamxp libamxo libamxrt libevent yajl"
RDEPENDS_${PN} += "libamxc libamxb libamxd libamxj libamxp libamxo libamxrt libevent yajl"

FILES_${PN} += "${BINDIR}/${COMPONENT}"
