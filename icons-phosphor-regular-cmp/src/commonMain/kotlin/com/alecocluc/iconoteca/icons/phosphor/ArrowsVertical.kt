package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ArrowsVertical: ImageVector
    get() {
        if (_ArrowsVertical != null) {
            return _ArrowsVertical!!
        }
        _ArrowsVertical = ImageVector.Builder(
            name = "ArrowsVertical",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(165.66f, 194.34f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 11.32f)
                lineToRelative(-32f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(120f, 212.69f)
                verticalLineTo(43.31f)
                lineTo(101.66f, 61.66f)
                arcTo(8f, 8f, 0f, false, true, 90.34f, 50.34f)
                lineToRelative(32f, -32f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineToRelative(32f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineTo(136f, 43.31f)
                verticalLineTo(212.69f)
                lineToRelative(18.34f, -18.35f)
                arcTo(8f, 8f, 0f, false, true, 165.66f, 194.34f)
                close()
            }
        }.build()
        return _ArrowsVertical!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsVertical: ImageVector? = null
