package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowsVertical: ImageVector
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
                moveTo(167.39f, 196.94f)
                arcToRelative(8f, 8f, 0f, false, true, -1.73f, 8.72f)
                lineToRelative(-32f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-32f, -32f)
                arcTo(8f, 8f, 0f, false, true, 96f, 192f)
                horizontalLineToRelative(24f)
                verticalLineTo(64f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, -5.66f, -13.66f)
                lineToRelative(32f, -32f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineToRelative(32f, 32f)
                arcTo(8f, 8f, 0f, false, true, 160f, 64f)
                horizontalLineTo(136f)
                verticalLineTo(192f)
                horizontalLineToRelative(24f)
                arcTo(8f, 8f, 0f, false, true, 167.39f, 196.94f)
                close()
            }
        }.build()
        return _ArrowsVertical!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsVertical: ImageVector? = null
