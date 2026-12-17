package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.StepOut: ImageVector
    get() {
        if (_StepOut != null) {
            return _StepOut!!
        }
        _StepOut = ImageVector.Builder(
            name = "StepOut",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(402f, 848f)
                quadTo(370f, 816f, 370f, 770f)
                quadTo(370f, 724f, 402f, 692f)
                quadTo(434f, 660f, 480f, 660f)
                quadTo(526f, 660f, 558f, 692f)
                quadTo(590f, 724f, 590f, 770f)
                quadTo(590f, 816f, 558f, 848f)
                quadTo(526f, 880f, 480f, 880f)
                quadTo(434f, 880f, 402f, 848f)
                close()
                moveTo(450f, 196f)
                lineTo(357f, 288f)
                quadTo(348f, 296f, 336f, 296.5f)
                quadTo(324f, 297f, 315f, 288f)
                quadTo(306f, 279f, 306f, 267f)
                quadTo(306f, 255f, 315f, 246f)
                lineTo(459f, 102f)
                quadTo(468f, 93f, 480f, 93f)
                quadTo(492f, 93f, 501f, 102f)
                lineTo(645f, 246f)
                quadTo(654f, 255f, 653.5f, 267f)
                quadTo(653f, 279f, 644f, 288f)
                quadTo(635f, 297f, 623f, 297f)
                quadTo(611f, 297f, 602f, 288f)
                lineTo(510f, 196f)
                lineTo(510f, 520f)
                quadTo(510f, 533f, 501.5f, 541.5f)
                quadTo(493f, 550f, 480f, 550f)
                quadTo(467f, 550f, 458.5f, 541.5f)
                quadTo(450f, 533f, 450f, 520f)
                lineTo(450f, 196f)
                close()
            }
        }.build()
        return _StepOut!!
    }

@Suppress("ObjectPropertyName")
private var _StepOut: ImageVector? = null
