package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.DoNotDisturbOff: ImageVector
    get() {
        if (_DoNotDisturbOff != null) {
            return _DoNotDisturbOff!!
        }
        _DoNotDisturbOff = ImageVector.Builder(
            name = "DoNotDisturbOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(395f, 880f, 322f, 849.5f)
                quadTo(249f, 819f, 195f, 765f)
                quadTo(141f, 711f, 110.5f, 638f)
                quadTo(80f, 565f, 80f, 480f)
                quadTo(80f, 412f, 100f, 352f)
                quadTo(120f, 292f, 156f, 242f)
                lineTo(82f, 168f)
                quadTo(73f, 159f, 73f, 146.5f)
                quadTo(73f, 134f, 82f, 125f)
                quadTo(91f, 116f, 103.5f, 116f)
                quadTo(116f, 116f, 125f, 125f)
                lineTo(835f, 835f)
                quadTo(844f, 844f, 844f, 856f)
                quadTo(844f, 868f, 835f, 877f)
                quadTo(826f, 886f, 813.5f, 886f)
                quadTo(801f, 886f, 792f, 877f)
                lineTo(718f, 804f)
                quadTo(668f, 840f, 608f, 860f)
                quadTo(548f, 880f, 480f, 880f)
                close()
                moveTo(361f, 447f)
                lineTo(310f, 447f)
                quadTo(297f, 447f, 288.5f, 455.5f)
                quadTo(280f, 464f, 280f, 477f)
                quadTo(280f, 489f, 288.5f, 498f)
                quadTo(297f, 507f, 309f, 507f)
                lineTo(421f, 507f)
                lineTo(361f, 447f)
                close()
                moveTo(769f, 683f)
                lineTo(593f, 507f)
                lineTo(650f, 507f)
                quadTo(663f, 507f, 671.5f, 498.5f)
                quadTo(680f, 490f, 680f, 477f)
                quadTo(680f, 465f, 671.5f, 456f)
                quadTo(663f, 447f, 651f, 447f)
                lineTo(533f, 447f)
                lineTo(277f, 191f)
                quadTo(263f, 177f, 265f, 157.5f)
                quadTo(267f, 138f, 284f, 129f)
                quadTo(327f, 105f, 376.5f, 92.5f)
                quadTo(426f, 80f, 480f, 80f)
                quadTo(564f, 80f, 637f, 111f)
                quadTo(710f, 142f, 764f, 196f)
                quadTo(818f, 250f, 849f, 323f)
                quadTo(880f, 396f, 880f, 480f)
                quadTo(880f, 534f, 867.5f, 583f)
                quadTo(855f, 632f, 831f, 676f)
                quadTo(822f, 693f, 802.5f, 695f)
                quadTo(783f, 697f, 769f, 683f)
                close()
            }
        }.build()
        return _DoNotDisturbOff!!
    }

@Suppress("ObjectPropertyName")
private var _DoNotDisturbOff: ImageVector? = null
