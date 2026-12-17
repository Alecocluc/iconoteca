package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TurnSharpRight: ImageVector
    get() {
        if (_TurnSharpRight != null) {
            return _TurnSharpRight!!
        }
        _TurnSharpRight = ImageVector.Builder(
            name = "TurnSharpRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(250f, 840f)
                lineTo(250f, 590f)
                quadTo(250f, 565.25f, 267.63f, 547.62f)
                quadTo(285.25f, 530f, 310f, 530f)
                lineTo(650f, 530f)
                lineTo(650f, 234f)
                lineTo(560f, 324f)
                lineTo(518f, 282f)
                lineTo(680f, 120f)
                lineTo(842f, 282f)
                lineTo(800f, 324f)
                lineTo(710f, 234f)
                lineTo(710f, 530f)
                quadTo(710f, 554.75f, 692.38f, 572.37f)
                quadTo(674.75f, 590f, 650f, 590f)
                lineTo(310f, 590f)
                lineTo(310f, 840f)
                lineTo(250f, 840f)
                close()
            }
        }.build()
        return _TurnSharpRight!!
    }

@Suppress("ObjectPropertyName")
private var _TurnSharpRight: ImageVector? = null
