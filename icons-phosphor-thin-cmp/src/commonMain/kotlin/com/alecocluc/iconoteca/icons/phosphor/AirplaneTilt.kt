package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.AirplaneTilt: ImageVector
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
            ) {
                moveTo(180.67f, 113.1f)
                lineToRelative(31.05f, -29.23f)
                lineToRelative(0.09f, -0.08f)
                arcToRelative(28f, 28f, 0f, false, false, -39.6f, -39.6f)
                lineToRelative(-0.08f, 0.09f)
                lineTo(142.9f, 75.33f)
                lineTo(57.37f, 44.23f)
                arcToRelative(4f, 4f, 0f, false, false, -4.2f, 0.93f)
                lineToRelative(-24f, 24f)
                arcToRelative(4f, 4f, 0f, false, false, 0.61f, 6.16f)
                lineToRelative(68f, 45.29f)
                lineTo(78.35f, 140f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, false, -2.83f, 1.18f)
                lineToRelative(-24f, 24f)
                arcToRelative(4f, 4f, 0f, false, false, 1.34f, 6.54f)
                lineToRelative(38.42f, 15.36f)
                lineToRelative(15.34f, 38.37f)
                lineToRelative(0f, 0.09f)
                arcToRelative(4f, 4f, 0f, false, false, 6.59f, 1.23f)
                lineToRelative(23.93f, -23.93f)
                arcTo(4f, 4f, 0f, false, false, 116f, 200f)
                verticalLineTo(177.65f)
                lineToRelative(19.38f, -19.38f)
                lineToRelative(45.29f, 67.95f)
                arcToRelative(4f, 4f, 0f, false, false, 6.16f, 0.61f)
                lineToRelative(24f, -24f)
                arcToRelative(4f, 4f, 0f, false, false, 0.93f, -4.2f)
                close()
                moveToRelative(4f, 104.62f)
                lineToRelative(-45.29f, -67.94f)
                arcTo(4f, 4f, 0f, false, false, 136.4f, 148f)
                lineToRelative(-0.39f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -2.83f, 1.18f)
                lineToRelative(-24f, 24f)
                arcTo(4f, 4f, 0f, false, false, 108f, 176f)
                verticalLineToRelative(22.34f)
                lineTo(89.47f, 216.88f)
                lineTo(75.72f, 182.51f)
                arcToRelative(4f, 4f, 0f, false, false, -2.23f, -2.23f)
                lineTo(39.12f, 166.53f)
                lineTo(57.66f, 148f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, false, 2.83f, -1.17f)
                lineToRelative(24f, -24f)
                arcToRelative(4f, 4f, 0f, false, false, -0.61f, -6.16f)
                lineTo(38.28f, 71.37f)
                lineTo(57f, 52.62f)
                lineToRelative(85.61f, 31.13f)
                arcToRelative(4f, 4f, 0f, false, false, 4.28f, -1f)
                lineToRelative(31f, -32.93f)
                arcTo(20f, 20f, 0f, false, true, 206.2f, 78.09f)
                lineToRelative(-32.93f, 31f)
                arcToRelative(4f, 4f, 0f, false, false, -1f, 4.28f)
                lineTo(203.38f, 199f)
                close()
            }
        }.build()
        return _AirplaneTilt!!
    }

@Suppress("ObjectPropertyName")
private var _AirplaneTilt: ImageVector? = null
