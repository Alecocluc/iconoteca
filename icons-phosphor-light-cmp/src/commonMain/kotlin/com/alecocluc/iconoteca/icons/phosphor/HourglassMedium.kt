package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.HourglassMedium: ImageVector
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
                moveTo(198f, 75.64f)
                verticalLineTo(40f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(72f)
                arcTo(14f, 14f, 0f, false, false, 58f, 40f)
                verticalLineTo(76f)
                arcToRelative(14.06f, 14.06f, 0f, false, false, 5.6f, 11.2f)
                lineTo(118f, 128f)
                lineTo(63.6f, 168.8f)
                arcTo(14.06f, 14.06f, 0f, false, false, 58f, 180f)
                verticalLineToRelative(36f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(184f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(180.36f)
                arcToRelative(14.08f, 14.08f, 0f, false, false, -5.56f, -11.17f)
                lineTo(138f, 128f)
                lineToRelative(54.49f, -41.19f)
                arcTo(14.08f, 14.08f, 0f, false, false, 198f, 75.64f)
                close()
                moveTo(70f, 40f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(184f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(75.64f)
                arcToRelative(2f, 2f, 0f, false, true, -0.79f, 1.6f)
                lineTo(178.9f, 82f)
                horizontalLineTo(76.67f)
                lineTo(70.8f, 77.6f)
                arcTo(2f, 2f, 0f, false, true, 70f, 76f)
                close()
                moveToRelative(58f, 80.49f)
                lineTo(92.67f, 94f)
                horizontalLineTo(163f)
                close()
                moveToRelative(58f, 59.87f)
                verticalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(72f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(180f)
                arcToRelative(2f, 2f, 0f, false, true, 0.8f, -1.6f)
                lineTo(122f, 140f)
                verticalLineToRelative(28f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(140.06f)
                lineToRelative(51.21f, 38.7f)
                arcTo(2f, 2f, 0f, false, true, 186f, 180.36f)
                close()
            }
        }.build()
        return _HourglassMedium!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassMedium: ImageVector? = null
