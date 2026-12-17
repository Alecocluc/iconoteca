package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.WifiSlash: ImageVector
    get() {
        if (_WifiSlash != null) {
            return _WifiSlash!!
        }
        _WifiSlash = ImageVector.Builder(
            name = "WifiSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.92f, 210.62f)
                arcToRelative(8f, 8f, 0f, true, true, -11.84f, 10.76f)
                lineToRelative(-33.67f, -37f)
                lineToRelative(-28.1f, 33.88f)
                arcTo(15.93f, 15.93f, 0f, false, true, 128f, 224f)
                horizontalLineToRelative(0f)
                arcToRelative(15.93f, 15.93f, 0f, false, true, -12.31f, -5.77f)
                lineTo(11.65f, 92.8f)
                arcTo(15.65f, 15.65f, 0f, false, true, 8.11f, 80.91f)
                arcTo(15.93f, 15.93f, 0f, false, true, 14.28f, 70.1f)
                arcTo(187.93f, 187.93f, 0f, false, true, 46.63f, 50.39f)
                lineToRelative(-4.55f, -5f)
                arcTo(8f, 8f, 0f, true, true, 53.92f, 34.62f)
                close()
                moveToRelative(34f, -129.71f)
                arcToRelative(15.93f, 15.93f, 0f, false, false, -6.17f, -10.81f)
                arcTo(186.67f, 186.67f, 0f, false, false, 128f, 32f)
                arcToRelative(190.62f, 190.62f, 0f, false, false, -35.36f, 3.3f)
                arcTo(8f, 8f, 0f, false, false, 88.2f, 48.54f)
                lineToRelative(94.65f, 104.12f)
                arcToRelative(8f, 8f, 0f, false, false, 5.92f, 2.62f)
                horizontalLineTo(189f)
                arcToRelative(8f, 8f, 0f, false, false, 6f, -2.9f)
                lineTo(244.35f, 92.8f)
                arcTo(15.65f, 15.65f, 0f, false, false, 247.89f, 80.91f)
                close()
            }
        }.build()
        return _WifiSlash!!
    }

@Suppress("ObjectPropertyName")
private var _WifiSlash: ImageVector? = null
