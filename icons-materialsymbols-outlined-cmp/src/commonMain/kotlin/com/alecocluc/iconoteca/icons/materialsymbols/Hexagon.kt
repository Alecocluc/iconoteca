package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Hexagon: ImageVector
    get() {
        if (_Hexagon != null) {
            return _Hexagon!!
        }
        _Hexagon = ImageVector.Builder(
            name = "Hexagon",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(272f, 840f)
                lineTo(64f, 480f)
                lineTo(272f, 120f)
                lineTo(688f, 120f)
                lineTo(896f, 480f)
                lineTo(688f, 840f)
                lineTo(272f, 840f)
                close()
                moveTo(306f, 780f)
                lineTo(654f, 780f)
                lineTo(826f, 480f)
                lineTo(654f, 180f)
                lineTo(306f, 180f)
                lineTo(133f, 480f)
                lineTo(306f, 780f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Hexagon!!
    }

@Suppress("ObjectPropertyName")
private var _Hexagon: ImageVector? = null
