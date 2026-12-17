package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.NumberSquareSeven: ImageVector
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
                moveTo(155.28f, 85.71f)
                arcToRelative(4f, 4f, 0f, false, true, 0.48f, 3.66f)
                lineToRelative(-32f, 88f)
                arcTo(4f, 4f, 0f, false, true, 120f, 180f)
                arcToRelative(4.12f, 4.12f, 0f, false, true, -1.37f, -0.24f)
                arcToRelative(4f, 4f, 0f, false, true, -2.39f, -5.13f)
                lineTo(146.29f, 92f)
                horizontalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(48f)
                arcTo(4f, 4f, 0f, false, true, 155.28f, 85.71f)
                close()
            }
        }.build()
        return _NumberSquareSeven!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSquareSeven: ImageVector? = null
