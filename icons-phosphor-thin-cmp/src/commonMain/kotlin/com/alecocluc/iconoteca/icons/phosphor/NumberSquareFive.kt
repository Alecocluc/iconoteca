package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.NumberSquareFive: ImageVector
    get() {
        if (_NumberSquareFive != null) {
            return _NumberSquareFive!!
        }
        _NumberSquareFive = ImageVector.Builder(
            name = "NumberSquareFive",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 36f)
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 36f, 48f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 208f, 36f)
                close()
                moveToRelative(4f, 172f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveTo(115.39f, 84f)
                lineToRelative(-5.87f, 35.21f)
                arcTo(33.26f, 33.26f, 0f, false, true, 124f, 116f)
                arcToRelative(32f, 32f, 0f, false, true, 0f, 64f)
                arcToRelative(31.62f, 31.62f, 0f, false, true, -22.86f, -9.2f)
                arcToRelative(4f, 4f, 0f, true, true, 5.72f, -5.6f)
                arcTo(23.67f, 23.67f, 0f, false, false, 124f, 172f)
                arcToRelative(24f, 24f, 0f, false, false, 0f, -48f)
                arcToRelative(23.67f, 23.67f, 0f, false, false, -17.14f, 6.8f)
                arcToRelative(4f, 4f, 0f, false, true, -6.81f, -3.46f)
                lineToRelative(8f, -48f)
                arcTo(4f, 4f, 0f, false, true, 112f, 76f)
                horizontalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                close()
            }
        }.build()
        return _NumberSquareFive!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSquareFive: ImageVector? = null
