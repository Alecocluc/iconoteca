package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.HourglassMedium: ImageVector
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
            ) {
                moveTo(196f, 75.64f)
                verticalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(72f)
                arcTo(12f, 12f, 0f, false, false, 60f, 40f)
                verticalLineTo(76f)
                arcToRelative(12f, 12f, 0f, false, false, 4.8f, 9.6f)
                lineTo(121.33f, 128f)
                lineTo(64.8f, 170.4f)
                arcTo(12f, 12f, 0f, false, false, 60f, 180f)
                verticalLineToRelative(36f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(180.36f)
                arcToRelative(12.05f, 12.05f, 0f, false, false, -4.76f, -9.57f)
                lineTo(134.63f, 128f)
                lineToRelative(56.61f, -42.79f)
                arcTo(12.05f, 12.05f, 0f, false, false, 196f, 75.64f)
                close()
                moveTo(128f, 123f)
                lineTo(86.67f, 92f)
                horizontalLineTo(169f)
                close()
                moveToRelative(60f, 57.37f)
                verticalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(180f)
                arcToRelative(4f, 4f, 0f, false, true, 1.6f, -3.2f)
                lineTo(124f, 136f)
                verticalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(136f)
                lineToRelative(54.41f, 41.13f)
                arcTo(4f, 4f, 0f, false, true, 188f, 180.36f)
                close()
                moveToRelative(0f, -104.72f)
                arcToRelative(4f, 4f, 0f, false, true, -1.59f, 3.19f)
                lineTo(179.58f, 84f)
                horizontalLineTo(76f)
                lineToRelative(-6.4f, -4.8f)
                arcTo(4f, 4f, 0f, false, true, 68f, 76f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
            }
        }.build()
        return _HourglassMedium!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassMedium: ImageVector? = null
