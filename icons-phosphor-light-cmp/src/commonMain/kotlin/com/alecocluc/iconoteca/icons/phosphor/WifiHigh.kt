package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.WifiHigh: ImageVector
    get() {
        if (_WifiHigh != null) {
            return _WifiHigh!!
        }
        _WifiHigh = ImageVector.Builder(
            name = "WifiHigh",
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
                moveTo(235.81f, 88.55f)
                arcToRelative(170f, 170f, 0f, false, false, -215.62f, 0f)
                arcToRelative(6f, 6f, 0f, true, false, 7.62f, 9.27f)
                arcToRelative(158f, 158f, 0f, false, true, 200.38f, 0f)
                arcToRelative(6f, 6f, 0f, true, false, 7.62f, -9.27f)
                close()
                moveToRelative(-32.08f, 35.79f)
                arcToRelative(122f, 122f, 0f, false, false, -151.46f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 7.46f, 9.41f)
                arcToRelative(110f, 110f, 0f, false, true, 136.54f, 0f)
                arcTo(6f, 6f, 0f, false, false, 200f, 135f)
                arcToRelative(6f, 6f, 0f, false, false, 3.73f, -10.7f)
                close()
                moveToRelative(-32.2f, 35.81f)
                arcToRelative(74f, 74f, 0f, false, false, -87.06f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 7.06f, 9.7f)
                arcToRelative(62f, 62f, 0f, false, true, 72.94f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 8.38f, -1.32f)
                arcTo(6f, 6f, 0f, false, false, 171.53f, 160.15f)
                close()
            }
        }.build()
        return _WifiHigh!!
    }

@Suppress("ObjectPropertyName")
private var _WifiHigh: ImageVector? = null
