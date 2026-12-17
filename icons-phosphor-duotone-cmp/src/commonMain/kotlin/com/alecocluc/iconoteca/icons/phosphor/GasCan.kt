package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.GasCan: ImageVector
    get() {
        if (_GasCan != null) {
            return _GasCan!!
        }
        _GasCan = ImageVector.Builder(
            name = "GasCan",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 40f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(107.31f)
                arcToRelative(8f, 8f, 0f, false, true, 2.34f, -5.65f)
                lineToRelative(67.32f, -67.32f)
                arcTo(8f, 8f, 0f, false, true, 123.31f, 32f)
                horizontalLineTo(200f)
                arcTo(8f, 8f, 0f, false, true, 208f, 40f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 24f)
                horizontalLineTo(123.31f)
                arcTo(15.86f, 15.86f, 0f, false, false, 112f, 28.69f)
                lineTo(101.66f, 39f)
                lineTo(91.31f, 28.69f)
                arcToRelative(16f, 16f, 0f, false, false, -22.62f, 0f)
                lineToRelative(-24f, 24f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, 22.62f)
                lineTo(55f, 85.66f)
                lineTo(44.69f, 96f)
                arcTo(15.86f, 15.86f, 0f, false, false, 40f, 107.31f)
                verticalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 200f, 24f)
                close()
                moveTo(56f, 64f)
                lineTo(80f, 40f)
                lineTo(90.34f, 50.34f)
                lineToRelative(-24f, 24f)
                close()
                moveTo(200f, 216f)
                horizontalLineTo(56f)
                verticalLineTo(107.31f)
                lineToRelative(16f, -16f)
                horizontalLineToRelative(0f)
                lineTo(123.31f, 40f)
                horizontalLineTo(200f)
                close()
                moveTo(128f, 64f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(136f)
                arcTo(8f, 8f, 0f, false, true, 128f, 64f)
                close()
                moveToRelative(52.8f, 62.4f)
                lineTo(141.33f, 156f)
                lineToRelative(39.47f, 29.6f)
                arcToRelative(8f, 8f, 0f, true, true, -9.6f, 12.8f)
                lineTo(128f, 166f)
                lineTo(84.8f, 198.4f)
                arcToRelative(8f, 8f, 0f, false, true, -9.6f, -12.8f)
                lineTo(114.67f, 156f)
                lineTo(75.2f, 126.4f)
                arcToRelative(8f, 8f, 0f, false, true, 9.6f, -12.8f)
                lineTo(128f, 146f)
                lineToRelative(43.2f, -32.4f)
                arcToRelative(8f, 8f, 0f, false, true, 9.6f, 12.8f)
                close()
            }
        }.build()
        return _GasCan!!
    }

@Suppress("ObjectPropertyName")
private var _GasCan: ImageVector? = null
