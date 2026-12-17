package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Shades: ImageVector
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
                moveTo(152f, 880f)
                quadTo(138f, 880f, 129f, 872.5f)
                quadTo(120f, 865f, 120f, 848f)
                lineTo(120f, 135f)
                lineTo(110f, 135f)
                quadTo(97f, 135f, 88.5f, 126.5f)
                quadTo(80f, 118f, 80f, 105f)
                quadTo(80f, 92f, 88.5f, 83.5f)
                quadTo(97f, 75f, 110f, 75f)
                lineTo(850f, 75f)
                quadTo(863f, 75f, 871.5f, 83.5f)
                quadTo(880f, 92f, 880f, 105f)
                quadTo(880f, 118f, 871.5f, 126.5f)
                quadTo(863f, 135f, 850f, 135f)
                lineTo(839f, 135f)
                lineTo(839f, 848f)
                quadTo(839f, 865f, 830f, 872.5f)
                quadTo(821f, 880f, 807f, 880f)
                quadTo(727f, 880f, 661.5f, 811f)
                quadTo(596f, 742f, 579f, 670f)
                lineTo(380f, 670f)
                quadTo(363f, 742f, 297.5f, 811f)
                quadTo(232f, 880f, 152f, 880f)
                close()
                moveTo(180f, 810f)
                quadTo(245f, 789f, 286f, 734f)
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
                quadTo(633f, 679f, 673f, 734f)
                quadTo(713f, 789f, 779f, 810f)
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
