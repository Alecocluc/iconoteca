package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.NumberSquareFive: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 48f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(208f)
                arcTo(8f, 8f, 0f, false, true, 216f, 48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 32f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 208f, 32f)
                close()
                moveToRelative(0f, 176f)
                horizontalLineTo(48f)
                verticalLineTo(48f)
                horizontalLineTo(208f)
                verticalLineTo(208f)
                close()
                moveTo(118.78f, 88f)
                lineToRelative(-4.19f, 25.14f)
                arcTo(38.8f, 38.8f, 0f, false, true, 124f, 112f)
                arcToRelative(36f, 36f, 0f, false, true, 0f, 72f)
                arcToRelative(35.54f, 35.54f, 0f, false, true, -25.71f, -10.4f)
                arcToRelative(8f, 8f, 0f, true, true, 11.42f, -11.2f)
                arcTo(19.73f, 19.73f, 0f, false, false, 124f, 168f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, -40f)
                arcToRelative(19.73f, 19.73f, 0f, false, false, -14.29f, 5.6f)
                arcToRelative(8f, 8f, 0f, false, true, -13.6f, -6.92f)
                lineToRelative(8f, -48f)
                arcTo(8f, 8f, 0f, false, true, 112f, 72f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
            }
        }.build()
        return _NumberSquareFive!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSquareFive: ImageVector? = null
