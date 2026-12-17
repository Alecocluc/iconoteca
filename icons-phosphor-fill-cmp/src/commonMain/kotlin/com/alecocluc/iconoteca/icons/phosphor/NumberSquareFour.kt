package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.NumberSquareFour: ImageVector
    get() {
        if (_NumberSquareFour != null) {
            return _NumberSquareFour!!
        }
        _NumberSquareFour = ImageVector.Builder(
            name = "NumberSquareFour",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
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
                moveTo(160f, 152f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(152f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, -7.59f, -10.53f)
                lineToRelative(24f, -72f)
                arcToRelative(8f, 8f, 0f, false, true, 15.18f, 5.06f)
                lineTo(107.1f, 136f)
                horizontalLineTo(136f)
                verticalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
            }
        }.build()
        return _NumberSquareFour!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSquareFour: ImageVector? = null
