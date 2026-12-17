package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.AirplaneTilt: ImageVector
    get() {
        if (_AirplaneTilt != null) {
            return _AirplaneTilt!!
        }
        _AirplaneTilt = ImageVector.Builder(
            name = "AirplaneTilt",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(209f, 81f)
                lineToRelative(-33f, 31f)
                lineToRelative(32f, 88f)
                lineToRelative(-24f, 24f)
                lineToRelative(-48f, -72f)
                lineToRelative(-24f, 24f)
                verticalLineToRelative(24f)
                lineTo(88f, 224f)
                lineTo(72f, 184f)
                lineTo(32f, 168f)
                lineToRelative(24f, -24f)
                horizontalLineTo(80f)
                lineToRelative(24f, -24f)
                lineTo(32f, 72f)
                lineTo(56f, 48f)
                lineToRelative(88f, 32f)
                lineToRelative(31f, -33f)
                arcTo(24f, 24f, 0f, false, true, 209f, 81f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(185.33f, 114.21f)
                lineToRelative(29.14f, -27.43f)
                lineToRelative(0.17f, -0.16f)
                arcToRelative(32f, 32f, 0f, false, false, -45.26f, -45.26f)
                lineToRelative(-0.16f, 0.17f)
                lineTo(141.79f, 70.67f)
                lineToRelative(-83f, -30.2f)
                arcToRelative(8f, 8f, 0f, false, false, -8.39f, 1.86f)
                lineToRelative(-24f, 24f)
                arcToRelative(8f, 8f, 0f, false, false, 1.22f, 12.31f)
                lineToRelative(63.89f, 42.59f)
                lineTo(76.69f, 136f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, -5.65f, 2.34f)
                lineToRelative(-24f, 24f)
                arcTo(8f, 8f, 0f, false, false, 29f, 175.42f)
                lineToRelative(36.82f, 14.73f)
                lineToRelative(14.7f, 36.75f)
                lineToRelative(0.06f, 0.16f)
                arcToRelative(8f, 8f, 0f, false, false, 13.18f, 2.47f)
                lineToRelative(23.87f, -23.88f)
                arcTo(8f, 8f, 0f, false, false, 120f, 200f)
                verticalLineTo(179.31f)
                lineToRelative(14.76f, -14.76f)
                lineToRelative(42.59f, 63.89f)
                arcToRelative(8f, 8f, 0f, false, false, 12.31f, 1.22f)
                lineToRelative(24f, -24f)
                arcToRelative(8f, 8f, 0f, false, false, 1.86f, -8.39f)
                close()
                moveToRelative(-0.07f, 97.23f)
                lineToRelative(-42.59f, -63.89f)
                arcTo(8f, 8f, 0f, false, false, 136.8f, 144f)
                arcToRelative(7.09f, 7.09f, 0f, false, false, -0.79f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 2.34f)
                lineToRelative(-24f, 24f)
                arcTo(8f, 8f, 0f, false, false, 104f, 176f)
                verticalLineToRelative(20.69f)
                lineTo(90.93f, 209.76f)
                lineTo(79.43f, 181f)
                arcTo(8f, 8f, 0f, false, false, 75f, 176.57f)
                lineToRelative(-28.74f, -11.5f)
                lineTo(59.32f, 152f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -2.34f)
                lineToRelative(24f, -24f)
                arcToRelative(8f, 8f, 0f, false, false, -1.22f, -12.32f)
                lineTo(44.56f, 70.74f)
                lineToRelative(13.5f, -13.49f)
                lineToRelative(83.22f, 30.26f)
                arcToRelative(8f, 8f, 0f, false, false, 8.56f, -2f)
                lineToRelative(30.94f, -32.88f)
                arcTo(16f, 16f, 0f, false, true, 203.4f, 75.22f)
                lineToRelative(-32.87f, 30.94f)
                arcToRelative(8f, 8f, 0f, false, false, -2f, 8.56f)
                lineToRelative(30.26f, 83.22f)
                close()
            }
        }.build()
        return _AirplaneTilt!!
    }

@Suppress("ObjectPropertyName")
private var _AirplaneTilt: ImageVector? = null
