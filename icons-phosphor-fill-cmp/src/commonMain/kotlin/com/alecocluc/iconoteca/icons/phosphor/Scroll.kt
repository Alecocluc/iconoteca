package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Scroll: ImageVector
    get() {
        if (_Scroll != null) {
            return _Scroll!!
        }
        _Scroll = ImageVector.Builder(
            name = "Scroll",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220.8f, 169.6f)
                arcTo(8f, 8f, 0f, false, false, 216f, 168f)
                horizontalLineToRelative(-8f)
                verticalLineTo(64f)
                arcToRelative(32f, 32f, 0f, false, false, -32f, -32f)
                horizontalLineTo(40f)
                arcTo(32f, 32f, 0f, false, false, 8f, 64f)
                curveTo(8f, 77.61f, 18.05f, 85.54f, 19.2f, 86.4f)
                horizontalLineToRelative(0f)
                arcTo(7.89f, 7.89f, 0f, false, false, 24f, 88f)
                arcToRelative(8f, 8f, 0f, false, false, 4.87f, -14.33f)
                horizontalLineToRelative(0f)
                curveTo(28.83f, 73.62f, 24f, 69.74f, 24f, 64f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                verticalLineTo(192f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, 32f)
                horizontalLineTo(200f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, -32f)
                curveTo(232f, 178.39f, 222f, 170.46f, 220.8f, 169.6f)
                close()
                moveTo(104f, 96f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                close()
                moveToRelative(-8f, 40f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(104f)
                arcTo(8f, 8f, 0f, false, true, 96f, 136f)
                close()
                moveToRelative(104f, 72f)
                horizontalLineTo(107.71f)
                arcTo(31.82f, 31.82f, 0f, false, false, 112f, 192f)
                arcToRelative(26.92f, 26.92f, 0f, false, false, -1.21f, -8f)
                horizontalLineToRelative(102f)
                arcToRelative(12.58f, 12.58f, 0f, false, true, 3.23f, 8f)
                arcTo(16f, 16f, 0f, false, true, 200f, 208f)
                close()
            }
        }.build()
        return _Scroll!!
    }

@Suppress("ObjectPropertyName")
private var _Scroll: ImageVector? = null
