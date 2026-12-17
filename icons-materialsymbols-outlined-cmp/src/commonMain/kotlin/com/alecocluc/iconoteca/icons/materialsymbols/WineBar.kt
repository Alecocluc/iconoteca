package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.WineBar: ImageVector
    get() {
        if (_WineBar != null) {
            return _WineBar!!
        }
        _WineBar = ImageVector.Builder(
            name = "WineBar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 840f)
                lineTo(320f, 780f)
                lineTo(450f, 780f)
                lineTo(450f, 595f)
                quadTo(351f, 581f, 295.5f, 515.5f)
                quadTo(240f, 450f, 240f, 360f)
                lineTo(240f, 120f)
                lineTo(720f, 120f)
                lineTo(720f, 360f)
                quadTo(720f, 450f, 664.5f, 515.5f)
                quadTo(609f, 581f, 510f, 595f)
                lineTo(510f, 780f)
                lineTo(640f, 780f)
                lineTo(640f, 840f)
                lineTo(320f, 840f)
                close()
                moveTo(600.5f, 492.5f)
                quadTo(652f, 445f, 658f, 390f)
                lineTo(302f, 390f)
                quadTo(307f, 445f, 359f, 492.5f)
                quadTo(411f, 540f, 480f, 540f)
                quadTo(549f, 540f, 600.5f, 492.5f)
                close()
                moveTo(300f, 330f)
                lineTo(660f, 330f)
                lineTo(660f, 180f)
                lineTo(300f, 180f)
                lineTo(300f, 330f)
                close()
                moveTo(480f, 540f)
                close()
            }
        }.build()
        return _WineBar!!
    }

@Suppress("ObjectPropertyName")
private var _WineBar: ImageVector? = null
