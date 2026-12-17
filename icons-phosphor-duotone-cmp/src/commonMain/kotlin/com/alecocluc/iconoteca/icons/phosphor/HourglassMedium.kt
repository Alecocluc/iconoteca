package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.HourglassMedium: ImageVector
    get() {
        if (_HourglassMedium != null) {
            return _HourglassMedium!!
        }
        _HourglassMedium = ImageVector.Builder(
            name = "HourglassMedium",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(180.92f, 88f)
                lineTo(128f, 128f)
                lineTo(74.67f, 88f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 75.64f)
                verticalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(72f)
                arcTo(16f, 16f, 0f, false, false, 56f, 40f)
                verticalLineTo(76f)
                arcToRelative(16.07f, 16.07f, 0f, false, false, 6.4f, 12.8f)
                lineTo(114.67f, 128f)
                lineTo(62.4f, 167.2f)
                arcTo(16.07f, 16.07f, 0f, false, false, 56f, 180f)
                verticalLineToRelative(36f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(184f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(180.36f)
                arcToRelative(16.09f, 16.09f, 0f, false, false, -6.35f, -12.77f)
                lineTo(141.27f, 128f)
                lineToRelative(52.38f, -39.59f)
                arcTo(16.09f, 16.09f, 0f, false, false, 200f, 75.64f)
                close()
                moveTo(72f, 40f)
                horizontalLineTo(184f)
                verticalLineTo(75.64f)
                lineTo(178.23f, 80f)
                horizontalLineTo(77.33f)
                lineTo(72f, 76f)
                close()
                moveToRelative(56f, 78f)
                lineTo(98.67f, 96f)
                horizontalLineToRelative(58.4f)
                close()
                moveToRelative(56f, 98f)
                horizontalLineTo(72f)
                verticalLineTo(180f)
                lineToRelative(48f, -36f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(144.08f)
                lineToRelative(48f, 36.28f)
                close()
            }
        }.build()
        return _HourglassMedium!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassMedium: ImageVector? = null
