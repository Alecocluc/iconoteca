package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.NumberSquareFive: ImageVector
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
                moveTo(208f, 34f)
                horizontalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 34f, 48f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 208f, 34f)
                close()
                moveToRelative(2f, 174f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveTo(117.08f, 86f)
                lineToRelative(-5f, 30f)
                arcTo(36f, 36f, 0f, false, true, 124f, 114f)
                arcToRelative(34f, 34f, 0f, false, true, 0f, 68f)
                arcToRelative(33.6f, 33.6f, 0f, false, true, -24.29f, -9.8f)
                arcToRelative(6f, 6f, 0f, true, true, 8.58f, -8.4f)
                arcTo(21.65f, 21.65f, 0f, false, false, 124f, 170f)
                arcToRelative(22f, 22f, 0f, false, false, 0f, -44f)
                arcToRelative(21.65f, 21.65f, 0f, false, false, -15.71f, 6.2f)
                arcTo(6f, 6f, 0f, false, true, 98.08f, 127f)
                lineToRelative(8f, -48f)
                arcTo(6f, 6f, 0f, false, true, 112f, 74f)
                horizontalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                close()
            }
        }.build()
        return _NumberSquareFive!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSquareFive: ImageVector? = null
