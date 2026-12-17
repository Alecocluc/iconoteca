package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Villa: ImageVector
    get() {
        if (_Villa != null) {
            return _Villa!!
        }
        _Villa = ImageVector.Builder(
            name = "Villa",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 318f)
                lineTo(635f, 120f)
                lineTo(635f, 480f)
                lineTo(720f, 480f)
                quadTo(720f, 455.25f, 737.68f, 437.62f)
                quadTo(755.35f, 420f, 780.18f, 420f)
                quadTo(805f, 420f, 822.5f, 437.62f)
                quadTo(840f, 455.25f, 840f, 480f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(370f, 780f)
                lineTo(370f, 480f)
                lineTo(575f, 480f)
                lineTo(575f, 207f)
                lineTo(180f, 359f)
                lineTo(180f, 780f)
                close()
                moveTo(430f, 780f)
                lineTo(575f, 780f)
                lineTo(575f, 670f)
                lineTo(635f, 670f)
                lineTo(635f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 540f)
                lineTo(430f, 540f)
                lineTo(430f, 780f)
                close()
                moveTo(310f, 420f)
                close()
                moveTo(605f, 780f)
                close()
                moveTo(605f, 755f)
                close()
            }
        }.build()
        return _Villa!!
    }

@Suppress("ObjectPropertyName")
private var _Villa: ImageVector? = null
