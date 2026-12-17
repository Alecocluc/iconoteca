package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Steps: ImageVector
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
                lineTo(86f, 390f)
                quadTo(90f, 373f, 96.5f, 358f)
                quadTo(103f, 343f, 114f, 329f)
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
                quadTo(880f, 800f, 857f, 830.5f)
                quadTo(834f, 861f, 798f, 873f)
                lineTo(347f, 442f)
                quadTo(320f, 417f, 286f, 403.5f)
                quadTo(252f, 390f, 216f, 390f)
                close()
                moveTo(566f, 880f)
                quadTo(536f, 880f, 509f, 869f)
                quadTo(482f, 858f, 459f, 838f)
                lineTo(134f, 543f)
                quadTo(113f, 524f, 101f, 500f)
                quadTo(89f, 476f, 84f, 450f)
                lineTo(216f, 450f)
                quadTo(241f, 450f, 264.5f, 459.5f)
                quadTo(288f, 469f, 306f, 486f)
                lineTo(717f, 880f)
                lineTo(566f, 880f)
                close()
            }
        }.build()
        return _Steps!!
    }

@Suppress("ObjectPropertyName")
private var _Steps: ImageVector? = null
