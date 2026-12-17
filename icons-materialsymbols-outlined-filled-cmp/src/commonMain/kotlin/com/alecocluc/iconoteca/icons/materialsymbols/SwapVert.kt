package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SwapVert: ImageVector
    get() {
        if (_SwapVert != null) {
            return _SwapVert!!
        }
        _SwapVert = ImageVector.Builder(
            name = "SwapVert",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(323f, 510f)
                lineTo(323f, 194f)
                lineTo(202f, 315f)
                lineTo(160f, 273f)
                lineTo(353f, 80f)
                lineTo(546f, 273f)
                lineTo(504f, 315f)
                lineTo(383f, 194f)
                lineTo(383f, 510f)
                lineTo(323f, 510f)
                close()
                moveTo(607f, 880f)
                lineTo(414f, 687f)
                lineTo(456f, 645f)
                lineTo(577f, 766f)
                lineTo(577f, 450f)
                lineTo(637f, 450f)
                lineTo(637f, 766f)
                lineTo(758f, 645f)
                lineTo(800f, 687f)
                lineTo(607f, 880f)
                close()
            }
        }.build()
        return _SwapVert!!
    }

@Suppress("ObjectPropertyName")
private var _SwapVert: ImageVector? = null
