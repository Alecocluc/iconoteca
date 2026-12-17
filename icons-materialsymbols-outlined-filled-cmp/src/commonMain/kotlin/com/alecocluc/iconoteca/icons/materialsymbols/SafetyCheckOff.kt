package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SafetyCheckOff: ImageVector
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
                moveTo(810f, 903f)
                lineTo(853f, 860f)
                lineTo(98f, 105f)
                lineTo(55f, 148f)
                lineTo(160f, 253f)
                lineTo(160f, 436f)
                quadTo(160f, 589f, 248.5f, 714.5f)
                quadTo(337f, 840f, 480f, 879f)
                quadTo(534f, 865f, 580f, 837f)
                quadTo(626f, 809f, 670f, 765f)
                lineTo(810f, 903f)
                close()
                moveTo(480f, 672f)
                quadTo(401f, 672f, 344f, 615f)
                quadTo(287f, 558f, 287f, 479f)
                quadTo(287f, 457f, 291.5f, 437f)
                quadTo(296f, 417f, 305f, 398f)
                lineTo(560f, 654f)
                quadTo(541f, 663f, 521f, 667.5f)
                quadTo(501f, 672f, 480f, 672f)
                close()
                moveTo(743f, 665f)
                quadTo(770f, 612f, 785f, 553.5f)
                quadTo(800f, 495f, 800f, 436f)
                lineTo(800f, 198f)
                lineTo(480f, 79f)
                lineTo(246f, 167f)
                lineTo(388f, 310f)
                quadTo(408f, 299f, 431.5f, 292.5f)
                quadTo(455f, 286f, 480f, 286f)
                quadTo(559f, 286f, 616f, 343f)
                quadTo(673f, 400f, 673f, 479f)
                quadTo(673f, 504f, 666.5f, 527.5f)
                quadTo(660f, 551f, 649f, 571f)
                lineTo(743f, 665f)
                close()
            }
        }.build()
        return _SafetyCheckOff!!
    }

@Suppress("ObjectPropertyName")
private var _SafetyCheckOff: ImageVector? = null
