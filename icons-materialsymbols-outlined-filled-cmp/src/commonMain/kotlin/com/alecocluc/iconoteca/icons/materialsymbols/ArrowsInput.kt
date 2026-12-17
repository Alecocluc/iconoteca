package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ArrowsInput: ImageVector
    get() {
        if (_ArrowsInput != null) {
            return _ArrowsInput!!
        }
        _ArrowsInput = ImageVector.Builder(
            name = "ArrowsInput",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(143f, 860f)
                lineTo(100f, 817f)
                lineTo(247f, 670f)
                lineTo(120f, 670f)
                lineTo(120f, 610f)
                lineTo(350f, 610f)
                lineTo(350f, 840f)
                lineTo(290f, 840f)
                lineTo(290f, 713f)
                lineTo(143f, 860f)
                close()
                moveTo(817f, 860f)
                lineTo(670f, 713f)
                lineTo(670f, 840f)
                lineTo(610f, 840f)
                lineTo(610f, 610f)
                lineTo(840f, 610f)
                lineTo(840f, 670f)
                lineTo(713f, 670f)
                lineTo(860f, 817f)
                lineTo(817f, 860f)
                close()
                moveTo(120f, 350f)
                lineTo(120f, 290f)
                lineTo(247f, 290f)
                lineTo(100f, 143f)
                lineTo(143f, 100f)
                lineTo(290f, 247f)
                lineTo(290f, 120f)
                lineTo(350f, 120f)
                lineTo(350f, 350f)
                lineTo(120f, 350f)
                close()
                moveTo(610f, 350f)
                lineTo(610f, 120f)
                lineTo(670f, 120f)
                lineTo(670f, 247f)
                lineTo(818f, 99f)
                lineTo(861f, 142f)
                lineTo(713f, 290f)
                lineTo(840f, 290f)
                lineTo(840f, 350f)
                lineTo(610f, 350f)
                close()
                moveTo(481f, 547f)
                quadTo(452.95f, 547f, 432.98f, 527.5f)
                quadTo(413f, 508f, 413f, 480f)
                quadTo(413f, 452f, 432.98f, 432.5f)
                quadTo(452.95f, 413f, 481f, 413f)
                quadTo(508.23f, 413f, 527.61f, 432.5f)
                quadTo(547f, 452f, 547f, 480f)
                quadTo(547f, 508f, 527.61f, 527.5f)
                quadTo(508.23f, 547f, 481f, 547f)
                close()
            }
        }.build()
        return _ArrowsInput!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsInput: ImageVector? = null
