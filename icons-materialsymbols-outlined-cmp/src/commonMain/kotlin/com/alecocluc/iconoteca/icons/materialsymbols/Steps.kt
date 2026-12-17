package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Steps: ImageVector
    get() {
        if (_Steps != null) {
            return _Steps!!
        }
        _Steps = ImageVector.Builder(
            name = "Steps",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 390f)
                quadTo(252f, 390f, 286f, 403.5f)
                quadTo(320f, 417f, 347f, 442f)
                lineTo(742f, 820f)
                lineTo(760f, 820f)
                quadTo(785.5f, 820f, 802.75f, 802.75f)
                quadTo(820f, 785.5f, 820f, 760f)
                quadTo(820f, 748.8f, 817.88f, 736.2f)
                quadTo(815.75f, 723.6f, 803f, 711f)
                lineTo(623f, 531f)
                lineTo(547f, 304f)
                lineTo(455f, 327f)
                quadTo(426f, 334f, 403f, 316.5f)
                quadTo(380f, 299f, 380f, 269f)
                lineTo(380f, 172f)
                lineTo(326f, 145f)
                lineTo(151f, 380f)
                quadTo(149f, 382f, 147.5f, 384.5f)
                quadTo(146f, 387f, 144f, 390f)
                lineTo(216f, 390f)
                close()
                moveTo(216f, 450f)
                lineTo(138f, 450f)
                quadTo(141f, 461f, 147f, 470.18f)
                quadTo(153f, 479.35f, 161f, 487f)
                lineTo(499f, 794f)
                quadTo(513f, 807f, 530f, 813.5f)
                quadTo(547f, 820f, 566f, 820f)
                lineTo(655f, 820f)
                lineTo(306f, 486f)
                quadTo(288f, 469f, 264.55f, 459.5f)
                quadTo(241.09f, 450f, 216f, 450f)
                close()
                moveTo(566f, 880f)
                quadTo(536f, 880f, 509f, 869f)
                quadTo(482f, 858f, 459f, 838f)
                lineTo(134f, 543f)
                quadTo(88f, 501f, 82.5f, 440f)
                quadTo(77f, 379f, 114f, 329f)
                lineTo(268f, 123f)
                quadTo(285f, 100f, 313.5f, 92.5f)
                quadTo(342f, 85f, 368f, 99f)
                lineTo(396f, 113f)
                quadTo(417f, 124f, 428.5f, 143f)
                quadTo(440f, 162f, 440f, 185f)
                lineTo(440f, 269f)
                lineTo(514f, 250f)
                quadTo(544f, 242f, 572f, 257.5f)
                quadTo(600f, 273f, 610f, 302f)
                lineTo(675f, 498f)
                lineTo(845f, 668f)
                quadTo(865f, 688f, 872.5f, 711f)
                quadTo(880f, 734f, 880f, 760f)
                quadTo(880f, 810f, 845f, 845f)
                quadTo(810f, 880f, 760f, 880f)
                lineTo(566f, 880f)
                close()
            }
        }.build()
        return _Steps!!
    }

@Suppress("ObjectPropertyName")
private var _Steps: ImageVector? = null
