package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.WifiMedium: ImageVector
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
            ) {
                moveTo(138f, 204f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 138f, 204f)
                close()
                moveToRelative(65.73f, -79.66f)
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
        return _WifiMedium!!
    }

@Suppress("ObjectPropertyName")
private var _WifiMedium: ImageVector? = null
