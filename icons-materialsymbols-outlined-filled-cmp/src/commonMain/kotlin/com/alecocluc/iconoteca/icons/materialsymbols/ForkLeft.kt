package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ForkLeft: ImageVector
    get() {
        if (_ForkLeft != null) {
            return _ForkLeft!!
        }
        _ForkLeft = ImageVector.Builder(
            name = "ForkLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(528f, 840f)
                lineTo(528f, 670f)
                quadTo(509f, 607f, 461.5f, 573f)
                quadTo(414f, 539f, 357f, 539f)
                quadTo(334f, 539f, 312f, 542f)
                quadTo(290f, 545f, 274f, 550f)
                lineTo(364f, 640f)
                lineTo(322f, 682f)
                lineTo(160f, 520f)
                lineTo(322f, 358f)
                lineTo(364f, 400f)
                lineTo(274f, 490f)
                quadTo(293f, 485f, 315f, 482f)
                quadTo(337f, 479f, 353f, 479f)
                quadTo(415f, 479f, 456.5f, 500f)
                quadTo(498f, 521f, 528f, 554f)
                lineTo(528f, 234f)
                lineTo(438f, 324f)
                lineTo(396f, 282f)
                lineTo(558f, 120f)
                lineTo(720f, 282f)
                lineTo(678f, 324f)
                lineTo(588f, 234f)
                lineTo(588f, 840f)
                lineTo(528f, 840f)
                close()
            }
        }.build()
        return _ForkLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ForkLeft: ImageVector? = null
