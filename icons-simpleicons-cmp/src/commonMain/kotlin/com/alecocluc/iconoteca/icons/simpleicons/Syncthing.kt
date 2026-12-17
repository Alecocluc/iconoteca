package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Syncthing: ImageVector
    get() {
        if (_Syncthing != null) {
            return _Syncthing!!
        }
        _Syncthing = ImageVector.Builder(
            name = "Syncthing",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                arcTo(12f, 12f, 0f, false, false, 0f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 12f, 0f)
                close()
                moveToRelative(0f, 2.412f)
                curveToRelative(3.115f, 0f, 5.885f, 1.5f, 7.629f, 3.815f)
                arcToRelative(1.834f, 1.834f, 0f, false, true, 1.564f, 3.162f)
                curveToRelative(0.23f, 0.818f, 0.354f, 1.68f, 0.354f, 2.57f)
                arcToRelative(9.504f, 9.504f, 0f, false, true, -2.166f, 6.05f)
                curveToRelative(0.128f, 0.281f, 0.189f, 0.595f, 0.162f, 0.92f)
                arcToRelative(1.854f, 1.854f, 0f, false, true, -2.004f, 1.678f)
                arcToRelative(1.86f, 1.86f, 0f, false, true, -0.877f, -0.322f)
                arcTo(9.486f, 9.486f, 0f, false, true, 12f, 21.505f)
                curveToRelative(-3.84f, 0f, -7.154f, -2.277f, -8.668f, -5.552f)
                curveToRelative(-0.3f, -0.01f, -0.601f, -0.092f, -0.879f, -0.254f)
                curveToRelative(-0.858f, -0.51f, -1.144f, -1.634f, -0.633f, -2.513f)
                curveToRelative(0.164f, -0.276f, 0.39f, -0.493f, 0.653f, -0.643f)
                arcToRelative(9.62f, 9.62f, 0f, false, true, -0.02f, -0.584f)
                curveToRelative(0f, -5.265f, 4.282f, -9.547f, 9.547f, -9.547f)
                close()
                moveToRelative(0f, 1.227f)
                arcToRelative(8.311f, 8.311f, 0f, false, false, -8.31f, 8.683f)
                curveToRelative(0.22f, 0.036f, 0.439f, 0.111f, 0.644f, 0.23f)
                curveToRelative(0.323f, 0.2f, 0.564f, 0.484f, 0.713f, 0.805f)
                lineToRelative(6.984f, -0.644f)
                arcToRelative(1.78f, 1.78f, 0f, false, true, 0.787f, -1.08f)
                curveToRelative(0.288f, -0.19f, 0.612f, -0.286f, 0.936f, -0.295f)
                curveToRelative(0.34f, -0.01f, 0.68f, 0.08f, 0.978f, 0.254f)
                lineToRelative(3.51f, -2.914f)
                arcToRelative(1.82f, 1.82f, 0f, false, true, 0.317f, -1.84f)
                arcTo(8.3f, 8.3f, 0f, false, false, 12f, 3.638f)
                close()
                moveToRelative(7.027f, 5.98f)
                lineToRelative(-3.502f, 2.91f)
                arcToRelative(1.829f, 1.829f, 0f, false, true, -0.23f, 1.719f)
                lineToRelative(1.904f, 2.744f)
                curveToRelative(0.212f, -0.06f, 0.436f, -0.085f, 0.668f, -0.066f)
                curveToRelative(0.238f, 0.024f, 0.46f, 0.092f, 0.66f, 0.193f)
                arcToRelative(8.285f, 8.285f, 0f, false, false, 1.793f, -5.16f)
                arcToRelative(8.38f, 8.38f, 0f, false, false, -0.265f, -2.092f)
                arcToRelative(1.835f, 1.835f, 0f, false, true, -1.028f, -0.248f)
                close()
                moveToRelative(-6.886f, 4.315f)
                lineToRelative(-6.975f, 0.644f)
                arcToRelative(1.8f, 1.8f, 0f, false, true, -0.66f, 1.004f)
                arcTo(8.312f, 8.312f, 0f, false, false, 12f, 20.279f)
                arcToRelative(8.294f, 8.294f, 0f, false, false, 3.938f, -0.986f)
                arcToRelative(1.845f, 1.845f, 0f, false, true, -0.075f, -0.69f)
                curveToRelative(0.028f, -0.341f, 0.148f, -0.65f, 0.332f, -0.908f)
                lineTo(14.29f, 14.95f)
                arcToRelative(1.839f, 1.839f, 0f, false, true, -2.148f, -1.015f)
                close()
            }
        }.build()
        return _Syncthing!!
    }

@Suppress("ObjectPropertyName")
private var _Syncthing: ImageVector? = null
