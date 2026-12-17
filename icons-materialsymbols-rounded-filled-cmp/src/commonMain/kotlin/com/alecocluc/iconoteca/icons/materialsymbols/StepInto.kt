package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.StepInto: ImageVector
    get() {
        if (_StepInto != null) {
            return _StepInto!!
        }
        _StepInto = ImageVector.Builder(
            name = "StepInto",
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
                moveTo(450f, 435f)
                lineTo(450f, 111f)
                quadTo(450f, 98f, 458.5f, 89.5f)
                quadTo(467f, 81f, 480f, 81f)
                quadTo(493f, 81f, 501.5f, 89.5f)
                quadTo(510f, 98f, 510f, 111f)
                lineTo(510f, 435f)
                lineTo(602f, 343f)
                quadTo(611f, 334f, 623f, 334f)
                quadTo(635f, 334f, 644f, 343f)
                quadTo(653f, 352f, 653f, 364.5f)
                quadTo(653f, 377f, 644f, 386f)
                lineTo(501f, 529f)
                quadTo(492f, 538f, 480f, 538f)
                quadTo(468f, 538f, 459f, 529f)
                lineTo(315f, 385f)
                quadTo(306f, 376f, 306f, 364f)
                quadTo(306f, 352f, 315f, 343f)
                quadTo(324f, 334f, 336f, 334f)
                quadTo(348f, 334f, 357f, 343f)
                lineTo(450f, 435f)
                close()
            }
        }.build()
        return _StepInto!!
    }

@Suppress("ObjectPropertyName")
private var _StepInto: ImageVector? = null
