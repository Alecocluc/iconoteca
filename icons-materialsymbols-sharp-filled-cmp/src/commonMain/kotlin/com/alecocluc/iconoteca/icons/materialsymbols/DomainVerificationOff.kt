package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.DomainVerificationOff: ImageVector
    get() {
        if (_DomainVerificationOff != null) {
            return _DomainVerificationOff!!
        }
        _DomainVerificationOff = ImageVector.Builder(
            name = "DomainVerificationOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(833f, 919f)
                lineTo(714f, 800f)
                lineTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(160f, 160f)
                lineTo(160f, 246f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(876f, 876f)
                lineTo(833f, 919f)
                close()
                moveTo(140f, 740f)
                lineTo(654f, 740f)
                lineTo(218f, 304f)
                lineTo(140f, 304f)
                lineTo(140f, 740f)
                close()
                moveTo(865f, 779f)
                lineTo(820f, 734f)
                lineTo(820f, 304f)
                lineTo(390f, 304f)
                lineTo(246f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 740f)
                quadTo(880f, 751f, 876f, 761f)
                quadTo(872f, 771f, 865f, 779f)
                close()
                moveTo(586f, 500f)
                lineTo(542f, 456f)
                lineTo(606f, 392f)
                lineTo(650f, 436f)
                lineTo(586f, 500f)
                close()
                moveTo(543f, 543f)
                lineTo(438f, 648f)
                lineTo(310f, 520f)
                lineTo(354f, 476f)
                lineTo(438f, 560f)
                lineTo(499f, 499f)
                lineTo(543f, 543f)
                close()
            }
        }.build()
        return _DomainVerificationOff!!
    }

@Suppress("ObjectPropertyName")
private var _DomainVerificationOff: ImageVector? = null
