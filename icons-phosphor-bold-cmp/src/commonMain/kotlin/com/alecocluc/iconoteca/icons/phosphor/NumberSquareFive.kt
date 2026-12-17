package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.NumberSquareFive: ImageVector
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
                moveTo(208f, 28f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 48f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 208f, 28f)
                close()
                moveToRelative(-4f, 176f)
                horizontalLineTo(52f)
                verticalLineTo(52f)
                horizontalLineTo(204f)
                close()
                moveTo(92.16f, 126f)
                lineToRelative(8f, -48f)
                arcTo(12f, 12f, 0f, false, true, 112f, 68f)
                horizontalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(122.17f)
                lineToRelative(-2.71f, 16.23f)
                arcTo(45.39f, 45.39f, 0f, false, true, 124f, 108f)
                arcToRelative(40f, 40f, 0f, false, true, 0f, 80f)
                arcToRelative(39.53f, 39.53f, 0f, false, true, -28.57f, -11.6f)
                arcToRelative(12f, 12f, 0f, true, true, 17.14f, -16.8f)
                arcTo(15.54f, 15.54f, 0f, false, false, 124f, 164f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, -32f)
                arcToRelative(15.54f, 15.54f, 0f, false, false, -11.43f, 4.4f)
                arcTo(12f, 12f, 0f, false, true, 92.16f, 126f)
                close()
            }
        }.build()
        return _NumberSquareFive!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSquareFive: ImageVector? = null
