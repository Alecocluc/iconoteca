package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.WifiX: ImageVector
    get() {
        if (_WifiX != null) {
            return _WifiX!!
        }
        _WifiX = ImageVector.Builder(
            name = "WifiX",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(138f, 204f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 138f, 204f)
                close()
                moveTo(208.48f, 80f)
                lineToRelative(19.76f, -19.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, -8.48f)
                lineTo(200f, 71.52f)
                lineTo(180.24f, 51.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 8.48f)
                lineTo(191.52f, 80f)
                lineTo(171.76f, 99.76f)
                arcToRelative(6f, 6f, 0f, true, false, 8.48f, 8.48f)
                lineTo(200f, 88.48f)
                lineToRelative(19.76f, 19.76f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                close()
                moveToRelative(-36.95f, 80.15f)
                arcToRelative(74f, 74f, 0f, false, false, -87.06f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 7.06f, 9.7f)
                arcToRelative(62f, 62f, 0f, false, true, 72.94f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 8.38f, -1.32f)
                arcTo(6f, 6f, 0f, false, false, 171.53f, 160.15f)
                close()
                moveTo(143.42f, 62.74f)
                arcToRelative(6f, 6f, 0f, true, false, 1.16f, -11.94f)
                curveToRelative(-5.47f, -0.53f, -11.05f, -0.8f, -16.58f, -0.8f)
                arcTo(170.32f, 170.32f, 0f, false, false, 20.19f, 88.55f)
                arcToRelative(6f, 6f, 0f, true, false, 7.62f, 9.27f)
                arcTo(158.26f, 158.26f, 0f, false, true, 128f, 62f)
                curveTo(133.14f, 62f, 138.33f, 62.25f, 143.42f, 62.74f)
                close()
                moveToRelative(-0.24f, 48.3f)
                arcToRelative(6f, 6f, 0f, false, false, 1.64f, -11.89f)
                arcTo(124f, 124f, 0f, false, false, 128f, 98f)
                arcToRelative(120.75f, 120.75f, 0f, false, false, -75.73f, 26.34f)
                arcToRelative(6f, 6f, 0f, false, false, 7.46f, 9.41f)
                arcTo(108.78f, 108.78f, 0f, false, true, 128f, 110f)
                arcTo(111.24f, 111.24f, 0f, false, true, 143.18f, 111f)
                close()
            }
        }.build()
        return _WifiX!!
    }

@Suppress("ObjectPropertyName")
private var _WifiX: ImageVector? = null
