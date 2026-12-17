package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.LightGroup: ImageVector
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
                lineTo(470f, 760f)
                quadTo(457f, 760f, 448.5f, 749.5f)
                quadTo(440f, 739f, 440f, 725f)
                quadTo(438f, 629f, 499f, 561.5f)
                quadTo(560f, 494f, 650f, 483f)
                lineTo(650f, 90f)
                lineTo(710f, 90f)
                lineTo(710f, 483f)
                quadTo(801f, 494f, 861.5f, 561.5f)
                quadTo(922f, 629f, 920f, 725f)
                quadTo(920f, 739f, 911.5f, 749.5f)
                quadTo(903f, 760f, 890f, 760f)
                lineTo(750f, 760f)
                quadTo(750f, 789f, 729.5f, 809.5f)
                quadTo(709f, 830f, 680f, 830f)
                close()
                moveTo(250f, 760f)
                lineTo(250f, 440f)
                lineTo(67f, 440f)
                quadTo(52f, 440f, 43f, 428f)
                quadTo(34f, 416f, 38f, 402f)
                lineTo(119f, 102f)
                quadTo(122f, 92f, 129.5f, 86f)
                quadTo(137f, 80f, 148f, 80f)
                lineTo(413f, 80f)
                quadTo(424f, 80f, 431.5f, 86f)
                quadTo(439f, 92f, 442f, 102f)
                lineTo(523f, 402f)
                quadTo(527f, 416f, 518f, 428f)
                quadTo(509f, 440f, 494f, 440f)
                lineTo(310f, 440f)
                lineTo(310f, 760f)
                lineTo(250f, 760f)
                close()
                moveTo(499f, 700f)
                lineTo(862f, 700f)
                quadTo(852f, 631f, 800.5f, 585.5f)
                quadTo(749f, 540f, 680f, 540f)
                quadTo(611f, 540f, 560f, 585.5f)
                quadTo(509f, 631f, 499f, 700f)
                close()
                moveTo(106f, 380f)
                lineTo(454f, 380f)
                lineTo(391f, 140f)
                lineTo(171f, 140f)
                lineTo(106f, 380f)
                close()
                moveTo(280f, 260f)
                close()
                moveTo(681f, 620f)
                close()
            }
        }.build()
        return _LightGroup!!
    }

@Suppress("ObjectPropertyName")
private var _LightGroup: ImageVector? = null
