package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.WifiMedium: ImageVector
    get() {
        if (_WifiMedium != null) {
            return _WifiMedium!!
        }
        _WifiMedium = ImageVector.Builder(
            name = "WifiMedium",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(202.33f, 130.94f)
                lineToRelative(-68.18f, 82.18f)
                arcToRelative(8f, 8f, 0f, false, true, -12.3f, 0f)
                lineTo(53.67f, 130.94f)
                arcToRelative(116f, 116f, 0f, false, true, 148.66f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(247.89f, 80.91f)
                arcToRelative(15.93f, 15.93f, 0f, false, false, -6.17f, -10.81f)
                arcTo(186.67f, 186.67f, 0f, false, false, 128f, 32f)
                arcTo(186.67f, 186.67f, 0f, false, false, 14.28f, 70.1f)
                arcTo(15.93f, 15.93f, 0f, false, false, 8.11f, 80.91f)
                arcTo(15.65f, 15.65f, 0f, false, false, 11.65f, 92.8f)
                lineToRelative(104f, 125.43f)
                arcTo(15.93f, 15.93f, 0f, false, false, 128f, 224f)
                horizontalLineToRelative(0f)
                arcToRelative(15.93f, 15.93f, 0f, false, false, 12.31f, -5.77f)
                horizontalLineToRelative(0f)
                lineToRelative(104f, -125.43f)
                arcTo(15.65f, 15.65f, 0f, false, false, 247.89f, 80.91f)
                close()
                moveTo(128f, 208f)
                lineToRelative(-62.87f, -75.8f)
                arcToRelative(107.89f, 107.89f, 0f, false, true, 125.74f, 0f)
                close()
                moveToRelative(73.12f, -88.16f)
                arcToRelative(124f, 124f, 0f, false, false, -146.24f, 0f)
                lineTo(24.09f, 82.74f)
                arcTo(170.76f, 170.76f, 0f, false, true, 128f, 48f)
                arcTo(170.76f, 170.76f, 0f, false, true, 231.91f, 82.74f)
                close()
            }
        }.build()
        return _WifiMedium!!
    }

@Suppress("ObjectPropertyName")
private var _WifiMedium: ImageVector? = null
