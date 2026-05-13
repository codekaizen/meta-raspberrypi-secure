SUMMARY = "dirtyflag-CVE-2026-43284"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "git://github.com/V4bel/dirtyfrag.git;protocol=https;branch=master"
SRCREV = "aab16fcada27142dd8ce8704906cf6736cf213b8"

S = "${WORKDIR}/git"

do_compile() {

    ${CC} ${CFLAGS} ${LDFLAGS} ${S}/exp.c -o ${B}/exp-cve-2026-43284
}

do_install() {

    install -d ${D}${bindir}
    install -m 0755 ${B}/exp-cve-2026-43284 ${D}${bindir}/exp-cve-2026-43284
}

FILES:${PN} = "${bindir}/exp-cve-2026-43284"
