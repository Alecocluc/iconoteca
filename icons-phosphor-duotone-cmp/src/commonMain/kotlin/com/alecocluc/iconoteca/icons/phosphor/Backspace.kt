package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Backspace: ImageVector
    get() {
        if (_Backspace != null) {
            return _Backspace!!
        }
        _Backspace = ImageVector.Builder(
            name = "Backspace",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 56f)
                verticalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(68.53f)
                arcToRelative(8f, 8f, 0f, false, true, -6.86f, -3.88f)
                lineTo(16f, 128f)
                lineTo(61.67f, 51.88f)
                arcTo(8f, 8f, 0f, false, true, 68.53f, 48f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 40f)
                horizontalLineTo(68.53f)
                arcToRelative(16.08f, 16.08f, 0f, false, false, -13.72f, 7.77f)
                lineTo(9.14f, 123.88f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 8.24f)
                lineToRelative(45.67f, 76.11f)
                arcTo(16.08f, 16.08f, 0f, false, false, 68.53f, 216f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 216f, 40f)
                close()
                moveTo(61.67f, 204.12f)
                lineTo(68.53f, 200f)
                horizontalLineToRelative(0f)
                close()
                moveTo(216f, 200f)
                horizontalLineTo(68.53f)
                lineToRelative(-43.2f, -72f)
                lineToRelative(43.2f, -72f)
                horizontalLineTo(216f)
                close()
                moveTo(106.34f, 146.34f)
                lineTo(124.69f, 128f)
                lineToRelative(-18.35f, -18.34f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(136f, 116.69f)
                lineToRelative(18.34f, -18.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                lineTo(147.31f, 128f)
                lineToRelative(18.35f, 18.34f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineTo(136f, 139.31f)
                lineToRelative(-18.34f, 18.35f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                close()
            }
        }.build()
        return _Backspace!!
    }

@Suppress("ObjectPropertyName")
private var _Backspace: ImageVector? = null
