package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SafetyCheckOff: ImageVector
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
                moveTo(649f, 571f)
                quadTo(660f, 551f, 666.5f, 527.5f)
                quadTo(673f, 504f, 673f, 479f)
                quadTo(673f, 400f, 616f, 343f)
                quadTo(559f, 286f, 480f, 286f)
                quadTo(455f, 286f, 431.5f, 292.5f)
                quadTo(408f, 299f, 388f, 310f)
                lineTo(649f, 571f)
                close()
                moveTo(743f, 665f)
                lineTo(698f, 619f)
                quadTo(718f, 584f, 729f, 529.5f)
                quadTo(740f, 475f, 740f, 436f)
                lineTo(740f, 240f)
                lineTo(480f, 144f)
                lineTo(292f, 213f)
                lineTo(246f, 167f)
                lineTo(480f, 79f)
                lineTo(800f, 198f)
                lineTo(800f, 436f)
                quadTo(800f, 495f, 785f, 553.5f)
                quadTo(770f, 612f, 743f, 665f)
                close()
                moveTo(810f, 903f)
                lineTo(670f, 765f)
                quadTo(626f, 809f, 580f, 837f)
                quadTo(534f, 865f, 480f, 879f)
                quadTo(337f, 840f, 248.5f, 714.5f)
                quadTo(160f, 589f, 160f, 436f)
                lineTo(160f, 253f)
                lineTo(55f, 148f)
                lineTo(98f, 105f)
                lineTo(853f, 860f)
                lineTo(810f, 903f)
                close()
                moveTo(424f, 517f)
                close()
                moveTo(499f, 419f)
                close()
                moveTo(480f, 817f)
                quadTo(522f, 803f, 560.5f, 777.5f)
                quadTo(599f, 752f, 628f, 722f)
                lineTo(560f, 654f)
                quadTo(541f, 663f, 521f, 667.5f)
                quadTo(501f, 672f, 480f, 672f)
                quadTo(401f, 672f, 344f, 615f)
                quadTo(287f, 558f, 287f, 479f)
                quadTo(287f, 457f, 291.5f, 437f)
                quadTo(296f, 417f, 305f, 398f)
                lineTo(220f, 313f)
                lineTo(220f, 436f)
                quadTo(220f, 566f, 293f, 672.5f)
                quadTo(366f, 779f, 480f, 817f)
                close()
            }
        }.build()
        return _SafetyCheckOff!!
    }

@Suppress("ObjectPropertyName")
private var _SafetyCheckOff: ImageVector? = null
