package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Mp: ImageVector
    get() {
        if (_Mp != null) {
            return _Mp!!
        }
        _Mp = ImageVector.Builder(
            name = "Mp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(233f, 600f)
                lineTo(283f, 600f)
                lineTo(283f, 410f)
                lineTo(340f, 410f)
                lineTo(340f, 537f)
                lineTo(390f, 537f)
                lineTo(390f, 410f)
                lineTo(446f, 410f)
                lineTo(446f, 600f)
                lineTo(496f, 600f)
                lineTo(496f, 360f)
                lineTo(233f, 360f)
                lineTo(233f, 600f)
                close()
                moveTo(550f, 600f)
                lineTo(600f, 600f)
                lineTo(600f, 537f)
                lineTo(726f, 537f)
                lineTo(726f, 360f)
                lineTo(550f, 360f)
                lineTo(550f, 600f)
                close()
                moveTo(600f, 487f)
                lineTo(600f, 410f)
                lineTo(676f, 410f)
                lineTo(676f, 487f)
                lineTo(600f, 487f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _Mp!!
    }

@Suppress("ObjectPropertyName")
private var _Mp: ImageVector? = null
