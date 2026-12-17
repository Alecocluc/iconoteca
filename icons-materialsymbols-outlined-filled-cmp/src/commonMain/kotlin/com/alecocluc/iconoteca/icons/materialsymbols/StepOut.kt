package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.StepOut: ImageVector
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
                moveTo(450f, 550f)
                lineTo(450f, 196f)
                lineTo(336f, 309f)
                lineTo(294f, 267f)
                lineTo(480f, 81f)
                lineTo(666f, 267f)
                lineTo(623f, 309f)
                lineTo(510f, 196f)
                lineTo(510f, 550f)
                lineTo(450f, 550f)
                close()
            }
        }.build()
        return _StepOut!!
    }

@Suppress("ObjectPropertyName")
private var _StepOut: ImageVector? = null
