package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Landscape: ImageVector
    get() {
        if (_Landscape != null) {
            return _Landscape!!
        }
        _Landscape = ImageVector.Builder(
            name = "Landscape",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 720f)
                lineTo(280f, 400f)
                lineTo(475f, 660f)
                lineTo(800f, 660f)
                lineTo(560f, 341f)
                lineTo(435f, 507f)
                lineTo(397f, 457f)
                lineTo(560f, 240f)
                lineTo(920f, 720f)
                lineTo(40f, 720f)
                close()
                moveTo(550f, 660f)
                close()
                moveTo(160f, 660f)
                lineTo(400f, 660f)
                lineTo(280f, 500f)
                lineTo(160f, 660f)
                close()
                moveTo(160f, 660f)
                lineTo(400f, 660f)
                lineTo(160f, 660f)
                close()
            }
        }.build()
        return _Landscape!!
    }

@Suppress("ObjectPropertyName")
private var _Landscape: ImageVector? = null
