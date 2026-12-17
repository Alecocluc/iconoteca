package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.HourglassSimpleLow: ImageVector
    get() {
        if (_HourglassSimpleLow != null) {
            return _HourglassSimpleLow!!
        }
        _HourglassSimpleLow = ImageVector.Builder(
            name = "HourglassSimpleLow",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(200f, 216f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, -5.66f, -13.66f)
                lineTo(77.87f, 176f)
                horizontalLineTo(178.13f)
                lineToRelative(27.51f, 26.34f)
                arcTo(8f, 8f, 0f, false, true, 200f, 216f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(211.18f, 196.56f)
                lineTo(139.57f, 128f)
                lineToRelative(71.61f, -68.56f)
                arcToRelative(1.59f, 1.59f, 0f, false, true, 0.13f, -0.13f)
                arcTo(16f, 16f, 0f, false, false, 200f, 32f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 44.69f, 59.31f)
                arcToRelative(1.59f, 1.59f, 0f, false, true, 0.13f, 0.13f)
                lineTo(116.43f, 128f)
                lineTo(44.82f, 196.56f)
                arcToRelative(1.59f, 1.59f, 0f, false, true, -0.13f, 0.13f)
                arcTo(16f, 16f, 0f, false, false, 56f, 224f)
                horizontalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 11.32f, -27.31f)
                arcTo(1.59f, 1.59f, 0f, false, true, 211.18f, 196.56f)
                close()
                moveTo(56f, 48f)
                horizontalLineToRelative(0f)
                verticalLineToRelative(0f)
                close()
                moveTo(158.21f, 168f)
                horizontalLineTo(97.79f)
                lineTo(128f, 139.08f)
                close()
                moveTo(200f, 48f)
                lineToRelative(-72f, 68.92f)
                lineTo(56f, 48f)
                close()
                moveTo(56f, 208f)
                lineToRelative(25.06f, -24f)
                horizontalLineToRelative(93.84f)
                lineTo(200f, 208f)
                close()
            }
        }.build()
        return _HourglassSimpleLow!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassSimpleLow: ImageVector? = null
