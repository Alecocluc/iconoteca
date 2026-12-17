package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.StepInto: ImageVector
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
                moveTo(480f, 550f)
                lineTo(294f, 364f)
                lineTo(336f, 322f)
                lineTo(450f, 435f)
                lineTo(450f, 81f)
                lineTo(510f, 81f)
                lineTo(510f, 435f)
                lineTo(623f, 322f)
                lineTo(666f, 364f)
                lineTo(480f, 550f)
                close()
            }
        }.build()
        return _StepInto!!
    }

@Suppress("ObjectPropertyName")
private var _StepInto: ImageVector? = null
