package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Polyline: ImageVector
    get() {
        if (_Polyline != null) {
            return _Polyline!!
        }
        _Polyline = ImageVector.Builder(
            name = "Polyline",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(620f, 880f)
                lineTo(620f, 785f)
                lineTo(310f, 630f)
                lineTo(120f, 630f)
                lineTo(120f, 410f)
                lineTo(295f, 410f)
                lineTo(420f, 270f)
                lineTo(420f, 80f)
                lineTo(640f, 80f)
                lineTo(640f, 300f)
                lineTo(474f, 300f)
                lineTo(340f, 450f)
                lineTo(340f, 579f)
                lineTo(620f, 718f)
                lineTo(620f, 660f)
                lineTo(840f, 660f)
                lineTo(840f, 880f)
                lineTo(620f, 880f)
                close()
            }
        }.build()
        return _Polyline!!
    }

@Suppress("ObjectPropertyName")
private var _Polyline: ImageVector? = null
