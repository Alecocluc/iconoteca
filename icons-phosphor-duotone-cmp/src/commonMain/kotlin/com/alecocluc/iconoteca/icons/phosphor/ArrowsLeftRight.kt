package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowsLeftRight: ImageVector
    get() {
        if (_ArrowsLeftRight != null) {
            return _ArrowsLeftRight!!
        }
        _ArrowsLeftRight = ImageVector.Builder(
            name = "ArrowsLeftRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 176f)
                lineToRelative(-32f, 32f)
                verticalLineTo(144f)
                close()
                moveTo(80f, 112f)
                verticalLineTo(48f)
                lineTo(48f, 80f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.66f, 170.34f)
                lineToRelative(-32f, -32f)
                arcTo(8f, 8f, 0f, false, false, 168f, 144f)
                verticalLineToRelative(24f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(168f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 13.66f, 5.66f)
                lineToRelative(32f, -32f)
                arcTo(8f, 8f, 0f, false, false, 213.66f, 170.34f)
                close()
                moveTo(184f, 188.69f)
                verticalLineTo(163.31f)
                lineTo(196.69f, 176f)
                close()
                moveToRelative(-109.66f, -71f)
                arcTo(8f, 8f, 0f, false, false, 88f, 112f)
                verticalLineTo(88f)
                horizontalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(88f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, -13.66f, -5.66f)
                lineToRelative(-32f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 11.32f)
                close()
                moveTo(72f, 67.31f)
                verticalLineTo(92.69f)
                lineTo(59.31f, 80f)
                close()
            }
        }.build()
        return _ArrowsLeftRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsLeftRight: ImageVector? = null
