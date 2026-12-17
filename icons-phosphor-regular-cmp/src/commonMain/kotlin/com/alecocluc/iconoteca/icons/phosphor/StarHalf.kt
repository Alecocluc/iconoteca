package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.StarHalf: ImageVector
    get() {
        if (_StarHalf != null) {
            return _StarHalf!!
        }
        _StarHalf = ImageVector.Builder(
            name = "StarHalf",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(234.5f, 114.38f)
                lineTo(229.27f, 119f)
                arcToRelative(8f, 8f, 0f, true, true, -10.52f, -12f)
                lineToRelative(5.23f, -4.57f)
                reflectiveCurveToRelative(0f, 0f, 0f, -0.07f)
                lineToRelative(-8.67f, -0.75f)
                arcToRelative(8f, 8f, 0f, true, true, 1.37f, -16f)
                lineToRelative(8.7f, 0.75f)
                arcToRelative(16f, 16f, 0f, false, true, 9.11f, 28.07f)
                close()
                moveToRelative(-60.7f, 43f)
                lineToRelative(2.86f, 12.41f)
                arcToRelative(8f, 8f, 0f, true, false, 15.59f, -3.6f)
                lineToRelative(-2.85f, -12.47f)
                lineToRelative(7.86f, -6.86f)
                arcToRelative(8f, 8f, 0f, false, false, -10.52f, -12.06f)
                lineToRelative(-7.86f, 6.87f)
                arcTo(16f, 16f, 0f, false, false, 173.8f, 157.4f)
                close()
                moveTo(136f, 51.15f)
                verticalLineTo(184.81f)
                lineToRelative(0.27f, 0.15f)
                lineToRelative(11.88f, 7.22f)
                arcToRelative(8f, 8f, 0f, false, true, -8.3f, 13.68f)
                lineTo(128f, 198.64f)
                lineToRelative(-51f, 31f)
                arcToRelative(16f, 16f, 0f, false, true, -23.84f, -17.34f)
                lineTo(66.61f, 153.8f)
                lineTo(21.5f, 114.38f)
                arcToRelative(16f, 16f, 0f, false, true, 9.11f, -28.07f)
                lineToRelative(59.46f, -5.14f)
                lineToRelative(23.21f, -55.36f)
                arcToRelative(15.95f, 15.95f, 0f, false, true, 29.44f, 0f)
                lineTo(166f, 81.17f)
                lineToRelative(10.74f, 0.93f)
                arcToRelative(8f, 8f, 0f, false, true, -1.38f, 16f)
                lineToRelative(-10.76f, -0.93f)
                arcToRelative(16f, 16f, 0f, false, true, -13.35f, -9.75f)
                close()
                moveTo(119.73f, 185f)
                lineToRelative(0.27f, -0.15f)
                verticalLineTo(51.15f)
                lineTo(104.8f, 87.37f)
                arcToRelative(16f, 16f, 0f, false, true, -13.35f, 9.75f)
                lineTo(32f, 102.25f)
                arcToRelative(0.58f, 0.58f, 0f, false, false, 0f, 0.1f)
                lineToRelative(45.13f, 39.34f)
                arcTo(16f, 16f, 0f, false, true, 82.2f, 157.4f)
                lineTo(68.68f, 215.94f)
                verticalLineToRelative(0f)
                close()
                moveToRelative(79.91f, 13.25f)
                arcToRelative(8f, 8f, 0f, false, false, -15.59f, 3.61f)
                lineToRelative(3.3f, 14.14f)
                verticalLineToRelative(0f)
                lineToRelative(-11.19f, -6.8f)
                arcToRelative(8f, 8f, 0f, true, false, -8.31f, 13.68f)
                lineToRelative(11.23f, 6.82f)
                arcToRelative(16f, 16f, 0f, false, false, 23.84f, -17.34f)
                close()
            }
        }.build()
        return _StarHalf!!
    }

@Suppress("ObjectPropertyName")
private var _StarHalf: ImageVector? = null
