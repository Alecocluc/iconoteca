package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.WifiHigh: ImageVector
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
                moveTo(144f, 204f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 144f, 204f)
                close()
                moveTo(239.61f, 83.91f)
                arcToRelative(176f, 176f, 0f, false, false, -223.22f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, 15.23f, 18.55f)
                arcToRelative(152f, 152f, 0f, false, true, 192.76f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, 15.23f, -18.55f)
                close()
                moveToRelative(-32.16f, 35.73f)
                arcToRelative(128f, 128f, 0f, false, false, -158.9f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, 14.9f, 18.81f)
                arcToRelative(104f, 104f, 0f, false, true, 129.1f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, 14.9f, -18.81f)
                close()
                moveTo(175.07f, 155.3f)
                arcToRelative(80.05f, 80.05f, 0f, false, false, -94.14f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, 14.14f, 19.4f)
                arcToRelative(56f, 56f, 0f, false, true, 65.86f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, 14.14f, -19.4f)
                close()
            }
        }.build()
        return _WifiHigh!!
    }

@Suppress("ObjectPropertyName")
private var _WifiHigh: ImageVector? = null
