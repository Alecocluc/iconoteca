package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.WifiSlash: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(238.2f, 87.69f)
                lineToRelative(-104f, 125.43f)
                arcToRelative(8f, 8f, 0f, false, true, -12.3f, 0f)
                lineTo(17.8f, 87.69f)
                arcToRelative(7.79f, 7.79f, 0f, false, true, 1.31f, -11.21f)
                arcToRelative(180.75f, 180.75f, 0f, false, true, 217.78f, 0f)
                arcTo(7.79f, 7.79f, 0f, false, true, 238.2f, 87.69f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(53.92f, 34.62f)
                arcTo(8f, 8f, 0f, true, false, 42.08f, 45.38f)
                lineToRelative(4.55f, 5f)
                arcTo(187.93f, 187.93f, 0f, false, false, 14.28f, 70.1f)
                arcTo(15.93f, 15.93f, 0f, false, false, 8.11f, 80.91f)
                arcTo(15.65f, 15.65f, 0f, false, false, 11.65f, 92.8f)
                lineToRelative(104f, 125.43f)
                arcTo(15.93f, 15.93f, 0f, false, false, 128f, 224f)
                horizontalLineToRelative(0f)
                arcToRelative(15.93f, 15.93f, 0f, false, false, 12.31f, -5.77f)
                lineToRelative(28.1f, -33.88f)
                lineToRelative(33.67f, 37f)
                arcToRelative(8f, 8f, 0f, true, false, 11.84f, -10.76f)
                close()
                moveTo(128f, 208f)
                lineTo(24.09f, 82.74f)
                arcTo(171.5f, 171.5f, 0f, false, true, 57.91f, 62.79f)
                lineToRelative(99.63f, 109.6f)
                close()
                moveTo(244.35f, 92.8f)
                lineToRelative(-49.42f, 59.58f)
                arcToRelative(8f, 8f, 0f, false, true, -12.32f, -10.21f)
                lineToRelative(49.3f, -59.43f)
                arcTo(170.76f, 170.76f, 0f, false, false, 128f, 48f)
                arcToRelative(175.15f, 175.15f, 0f, false, false, -32.39f, 3f)
                arcToRelative(8f, 8f, 0f, true, true, -3f, -15.72f)
                arcTo(190.62f, 190.62f, 0f, false, true, 128f, 32f)
                arcTo(186.67f, 186.67f, 0f, false, true, 241.72f, 70.1f)
                arcToRelative(15.93f, 15.93f, 0f, false, true, 6.17f, 10.81f)
                arcTo(15.65f, 15.65f, 0f, false, true, 244.35f, 92.8f)
                close()
            }
        }.build()
        return _WifiSlash!!
    }

@Suppress("ObjectPropertyName")
private var _WifiSlash: ImageVector? = null
