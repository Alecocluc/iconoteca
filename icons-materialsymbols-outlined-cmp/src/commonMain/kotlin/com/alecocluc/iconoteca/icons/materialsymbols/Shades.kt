package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Shades: ImageVector
    get() {
        if (_Shades != null) {
            return _Shades!!
        }
        _Shades = ImageVector.Builder(
            name = "Shades",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 879f)
                lineTo(120f, 135f)
                lineTo(80f, 135f)
                lineTo(80f, 75f)
                lineTo(880f, 75f)
                lineTo(880f, 135f)
                lineTo(839f, 135f)
                lineTo(839f, 880f)
                quadTo(745f, 880f, 672.5f, 821.5f)
                quadTo(600f, 763f, 579f, 670f)
                lineTo(380f, 670f)
                quadTo(358f, 762f, 286f, 820.5f)
                quadTo(214f, 879f, 120f, 879f)
                close()
                moveTo(180f, 810f)
                quadTo(245f, 788f, 286f, 733.5f)
                quadTo(327f, 679f, 327f, 610f)
                lineTo(327f, 135f)
                lineTo(180f, 135f)
                lineTo(180f, 810f)
                close()
                moveTo(387f, 610f)
                lineTo(573f, 610f)
                lineTo(573f, 135f)
                lineTo(387f, 135f)
                lineTo(387f, 610f)
                close()
                moveTo(779f, 810f)
                lineTo(779f, 135f)
                lineTo(633f, 135f)
                lineTo(633f, 610f)
                quadTo(633f, 679f, 673f, 734.5f)
                quadTo(713f, 790f, 779f, 810f)
                close()
                moveTo(327f, 135f)
                lineTo(180f, 135f)
                lineTo(327f, 135f)
                close()
                moveTo(779f, 135f)
                lineTo(633f, 135f)
                lineTo(779f, 135f)
                close()
            }
        }.build()
        return _Shades!!
    }

@Suppress("ObjectPropertyName")
private var _Shades: ImageVector? = null
