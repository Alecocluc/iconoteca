package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.NumberSquareSeven: ImageVector
    get() {
        if (_NumberSquareSeven != null) {
            return _NumberSquareSeven!!
        }
        _NumberSquareSeven = ImageVector.Builder(
            name = "NumberSquareSeven",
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
                moveTo(156.91f, 84.56f)
                arcToRelative(6f, 6f, 0f, false, true, 0.73f, 5.49f)
                lineToRelative(-32f, 88f)
                arcTo(6f, 6f, 0f, false, true, 120f, 182f)
                arcToRelative(6.15f, 6.15f, 0f, false, true, -2f, -0.36f)
                arcToRelative(6f, 6f, 0f, false, true, -3.59f, -7.69f)
                lineTo(143.43f, 94f)
                horizontalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(48f)
                arcTo(6f, 6f, 0f, false, true, 156.91f, 84.56f)
                close()
            }
        }.build()
        return _NumberSquareSeven!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSquareSeven: ImageVector? = null
