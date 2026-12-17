package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PushPinSlash: ImageVector
    get() {
        if (_PushPinSlash != null) {
            return _PushPinSlash!!
        }
        _PushPinSlash = ImageVector.Builder(
            name = "PushPinSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(52.44f, 36f)
                arcTo(6f, 6f, 0f, false, false, 43.56f, 44f)
                lineTo(71.27f, 74.51f)
                curveTo(61.78f, 76f, 50.6f, 80f, 39.22f, 89.18f)
                arcTo(14f, 14f, 0f, false, false, 38.1f, 110f)
                lineToRelative(49.71f, 49.71f)
                lineToRelative(-44.05f, 44f)
                arcToRelative(6f, 6f, 0f, true, false, 8.48f, 8.48f)
                lineToRelative(44.05f, -44.05f)
                lineTo(146f, 217.89f)
                arcToRelative(14f, 14f, 0f, false, false, 9.9f, 4.11f)
                quadToRelative(0.49f, 0f, 1f, 0f)
                arcToRelative(14f, 14f, 0f, false, false, 10.19f, -5.54f)
                arcToRelative(85.51f, 85.51f, 0f, false, false, 12.44f, -22.84f)
                lineToRelative(24f, 26.45f)
                arcToRelative(6f, 6f, 0f, true, false, 8.87f, -8.08f)
                close()
                moveTo(157.49f, 209.21f)
                arcToRelative(2f, 2f, 0f, false, true, -3f, 0.2f)
                lineTo(46.58f, 101.51f)
                arcToRelative(2f, 2f, 0f, false, true, 0.18f, -3f)
                curveToRelative(13.18f, -10.64f, 25.84f, -12.9f, 34.79f, -12.7f)
                lineTo(170f, 183.11f)
                curveTo(167.83f, 193.74f, 162.11f, 203.07f, 157.49f, 209.21f)
                close()
                moveToRelative(76.42f, -106.62f)
                lineToRelative(-44.65f, 44.78f)
                arcToRelative(6f, 6f, 0f, true, true, -8.5f, -8.47f)
                lineToRelative(44.65f, -44.79f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -2.84f)
                lineTo(164.73f, 30.59f)
                arcToRelative(2f, 2f, 0f, false, false, -2.83f, 0f)
                lineTo(120.68f, 71.94f)
                arcToRelative(6f, 6f, 0f, false, true, -8.5f, -8.47f)
                lineToRelative(41.23f, -41.36f)
                arcToRelative(14f, 14f, 0f, false, true, 19.81f, 0f)
                lineToRelative(60.69f, 60.69f)
                arcTo(14f, 14f, 0f, false, true, 233.91f, 102.59f)
                close()
            }
        }.build()
        return _PushPinSlash!!
    }

@Suppress("ObjectPropertyName")
private var _PushPinSlash: ImageVector? = null
