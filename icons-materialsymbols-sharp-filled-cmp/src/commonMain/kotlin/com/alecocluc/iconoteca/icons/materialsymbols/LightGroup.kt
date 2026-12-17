package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.LightGroup: ImageVector
    get() {
        if (_LightGroup != null) {
            return _LightGroup!!
        }
        _LightGroup = ImageVector.Builder(
            name = "LightGroup",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(130f, 880f)
                lineTo(130f, 820f)
                lineTo(430f, 820f)
                lineTo(430f, 880f)
                lineTo(130f, 880f)
                close()
                moveTo(680f, 830f)
                quadTo(651f, 830f, 630.5f, 809.5f)
                quadTo(610f, 789f, 610f, 760f)
                lineTo(440f, 760f)
                lineTo(440f, 725f)
                quadTo(440f, 629f, 500f, 561.5f)
                quadTo(560f, 494f, 650f, 483f)
                lineTo(650f, 90f)
                lineTo(710f, 90f)
                lineTo(710f, 483f)
                quadTo(801f, 494f, 860.5f, 561.5f)
                quadTo(920f, 629f, 920f, 725f)
                lineTo(920f, 760f)
                lineTo(750f, 760f)
                quadTo(750f, 789f, 729.5f, 809.5f)
                quadTo(709f, 830f, 680f, 830f)
                close()
                moveTo(250f, 760f)
                lineTo(250f, 440f)
                lineTo(28f, 440f)
                lineTo(125f, 80f)
                lineTo(436f, 80f)
                lineTo(533f, 440f)
                lineTo(310f, 440f)
                lineTo(310f, 760f)
                lineTo(250f, 760f)
                close()
            }
        }.build()
        return _LightGroup!!
    }

@Suppress("ObjectPropertyName")
private var _LightGroup: ImageVector? = null
