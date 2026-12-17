package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.WifiLow: ImageVector
    get() {
        if (_WifiLow != null) {
            return _WifiLow!!
        }
        _WifiLow = ImageVector.Builder(
            name = "WifiLow",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(171.68f, 167.88f)
                lineToRelative(-37.53f, 45.24f)
                arcToRelative(8f, 8f, 0f, false, true, -12.3f, 0f)
                lineTo(84.32f, 167.88f)
                arcToRelative(68f, 68f, 0f, false, true, 87.36f, 0f)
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
                lineToRelative(-32.1f, -38.7f)
                arcToRelative(60f, 60f, 0f, false, true, 64.2f, 0f)
                close()
                moveToRelative(42.37f, -51.08f)
                arcToRelative(75.89f, 75.89f, 0f, false, false, -84.74f, 0f)
                lineTo(24.09f, 82.74f)
                arcTo(170.76f, 170.76f, 0f, false, true, 128f, 48f)
                arcTo(170.76f, 170.76f, 0f, false, true, 231.91f, 82.74f)
                close()
            }
        }.build()
        return _WifiLow!!
    }

@Suppress("ObjectPropertyName")
private var _WifiLow: ImageVector? = null
