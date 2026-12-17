package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SafetyCheckOff: ImageVector
    get() {
        if (_SafetyCheckOff != null) {
            return _SafetyCheckOff!!
        }
        _SafetyCheckOff = ImageVector.Builder(
            name = "SafetyCheckOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(670f, 765f)
                quadTo(632f, 803f, 591f, 829.5f)
                quadTo(550f, 856f, 499f, 873f)
                quadTo(494f, 875f, 489.5f, 875.5f)
                quadTo(485f, 876f, 480f, 876f)
                quadTo(473f, 876f, 461f, 872f)
                quadTo(321f, 822f, 240.5f, 703f)
                quadTo(160f, 584f, 160f, 436f)
                lineTo(160f, 253f)
                lineTo(76f, 169f)
                quadTo(67f, 160f, 67f, 147.5f)
                quadTo(67f, 135f, 76f, 126f)
                quadTo(85f, 117f, 97.5f, 117f)
                quadTo(110f, 117f, 119f, 126f)
                lineTo(832f, 839f)
                quadTo(841f, 848f, 840.5f, 860.5f)
                quadTo(840f, 873f, 831f, 882f)
                quadTo(822f, 891f, 810f, 891f)
                quadTo(798f, 891f, 789f, 882f)
                lineTo(670f, 765f)
                close()
                moveTo(480f, 672f)
                quadTo(501f, 672f, 521f, 667.5f)
                quadTo(541f, 663f, 560f, 654f)
                lineTo(305f, 398f)
                quadTo(296f, 417f, 291.5f, 437f)
                quadTo(287f, 457f, 287f, 479f)
                quadTo(287f, 558f, 344f, 615f)
                quadTo(401f, 672f, 480f, 672f)
                close()
                moveTo(743f, 665f)
                lineTo(649f, 571f)
                quadTo(660f, 551f, 666.5f, 527.5f)
                quadTo(673f, 504f, 673f, 479f)
                quadTo(673f, 400f, 616f, 343f)
                quadTo(559f, 286f, 480f, 286f)
                quadTo(455f, 286f, 431.5f, 292.5f)
                quadTo(408f, 299f, 388f, 310f)
                lineTo(246f, 167f)
                lineTo(459f, 87f)
                quadTo(470f, 83f, 480f, 83f)
                quadTo(490f, 83f, 501f, 87f)
                lineTo(761f, 183f)
                quadTo(779f, 190f, 789.5f, 205.5f)
                quadTo(800f, 221f, 800f, 240f)
                lineTo(800f, 436f)
                quadTo(800f, 495f, 785f, 553.5f)
                quadTo(770f, 612f, 743f, 665f)
                close()
            }
        }.build()
        return _SafetyCheckOff!!
    }

@Suppress("ObjectPropertyName")
private var _SafetyCheckOff: ImageVector? = null
