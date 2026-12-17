package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowsDownUp: ImageVector
    get() {
        if (_ArrowsDownUp != null) {
            return _ArrowsDownUp!!
        }
        _ArrowsDownUp = ImageVector.Builder(
            name = "ArrowsDownUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 80f)
                horizontalLineTo(144f)
                lineToRelative(32f, -32f)
                close()
                moveTo(80f, 208f)
                lineToRelative(32f, -32f)
                horizontalLineTo(48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(112f, 168f)
                horizontalLineTo(88f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(168f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 13.66f)
                lineToRelative(32f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineToRelative(32f, -32f)
                arcTo(8f, 8f, 0f, false, false, 112f, 168f)
                close()
                moveTo(80f, 196.69f)
                lineTo(67.31f, 184f)
                horizontalLineTo(92.69f)
                close()
                moveTo(213.66f, 74.34f)
                lineToRelative(-32f, -32f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineToRelative(-32f, 32f)
                arcTo(8f, 8f, 0f, false, false, 144f, 88f)
                horizontalLineToRelative(24f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(88f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -13.66f)
                close()
                moveTo(163.31f, 72f)
                lineTo(176f, 59.31f)
                lineTo(188.69f, 72f)
                close()
            }
        }.build()
        return _ArrowsDownUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsDownUp: ImageVector? = null
