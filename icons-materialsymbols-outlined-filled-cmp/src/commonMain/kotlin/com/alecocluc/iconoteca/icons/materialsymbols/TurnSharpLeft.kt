package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TurnSharpLeft: ImageVector
    get() {
        if (_TurnSharpLeft != null) {
            return _TurnSharpLeft!!
        }
        _TurnSharpLeft = ImageVector.Builder(
            name = "TurnSharpLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(650f, 840f)
                lineTo(650f, 590f)
                lineTo(310f, 590f)
                quadTo(285.25f, 590f, 267.63f, 572.37f)
                quadTo(250f, 554.75f, 250f, 530f)
                lineTo(250f, 234f)
                lineTo(160f, 324f)
                lineTo(118f, 282f)
                lineTo(280f, 120f)
                lineTo(442f, 282f)
                lineTo(400f, 324f)
                lineTo(310f, 234f)
                lineTo(310f, 530f)
                lineTo(650f, 530f)
                quadTo(674.75f, 530f, 692.38f, 547.62f)
                quadTo(710f, 565.25f, 710f, 590f)
                lineTo(710f, 840f)
                lineTo(650f, 840f)
                close()
            }
        }.build()
        return _TurnSharpLeft!!
    }

@Suppress("ObjectPropertyName")
private var _TurnSharpLeft: ImageVector? = null
