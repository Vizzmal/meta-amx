SUMMARY = "USP backend implementation for amxb (Ambiorix bus)"
DESCRIPTION = "Loads as mod-amxb-usp.so under amxb; provides USP/ObusPa connectivity via libimtp/libusp."
HOMEPAGE = "https://gitlab.com/prpl-foundation/components/ambiorix/modules/amxb_backends/amxb_usp"
SECTION = "libs"

LICENSE = "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM = "file://LICENSE;md5=bb005226550a047f93eb1924998c2c2f"

FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

SRC_URI = "git://gitlab.com/prpl-foundation/components/ambiorix/modules/amxb_backends/amxb_usp.git;protocol=https;nobranch=1;"
SRC_URI += "file://0001-mod-amxb-usp-do-not-close-connection-on-EAGAIN-read.patch"
SRCREV = "v5.7.0"
SRCREV_kirkstone = "4837f74f8121d98d76ae3469c0126b64554ccee6"

S = "${WORKDIR}/git"

inherit pkgconfig config-ambiorix

COMPONENT = "mod-amxb-usp"

DEPENDS = " \
    m4-native \
    libamxc \
    libamxp \
    libamxd \
    libamxb \
    libamxo \
    libimtp \
    libusp \
    libuspi \
"

RDEPENDS:${PN} = " \
    libamxc \
    libamxp \
    libamxd \
    libamxb \
    libamxo \
    libimtp \
    libusp \
    libuspi \
"

FILES_SOLIBSDEV = ""

FILES:${PN} += "${bindir}/mods/usp/${COMPONENT}.so"
FILES:${PN} += "${sysconfdir}/amx/modules/usp/local-agent.odl"

INSANE_SKIP:${PN} += "dev-so"
