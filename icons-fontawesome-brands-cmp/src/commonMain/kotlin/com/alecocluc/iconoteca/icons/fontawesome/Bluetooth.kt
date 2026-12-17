package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Bluetooth: ImageVector
    get() {
        if (_Bluetooth != null) {
            return _Bluetooth!!
        }
        _Bluetooth = ImageVector.Builder(
            name = "Bluetooth",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260.6f, 171.1f)
                lineToRelative(-42.9f, 42.9f)
                lineToRelative(-0.3f, -86f)
                lineToRelative(43.2f, 43.1f)
                close()
                moveTo(217.4f, 390.9f)
                lineToRelative(43.1f, -43.1f)
                lineToRelative(-42.9f, -42.9f)
                lineToRelative(-0.2f, 86f)
                close()
                moveTo(384f, 259.4f)
                curveTo(384f, 465f, 312.1f, 512f, 198.9f, 512f)
                reflectiveCurveTo(0f, 465f, 0f, 259.4f)
                reflectiveCurveTo(83.4f, 0f, 196.6f, 0f)
                reflectiveCurveTo(384f, 53.9f, 384f, 259.4f)
                close()
                moveToRelative(-158.5f, 0f)
                lineToRelative(79.4f, -88.6f)
                lineToRelative(-125.1f, -134.3f)
                lineToRelative(0f, 176.9f)
                lineToRelative(-73.8f, -73.8f)
                lineToRelative(-27f, 26.9f)
                lineToRelative(92.7f, 93f)
                lineToRelative(-92.7f, 93f)
                lineToRelative(26.9f, 26.9f)
                lineToRelative(73.8f, -73.8f)
                lineToRelative(2.3f, 170f)
                lineToRelative(127.4f, -127.5f)
                lineToRelative(-83.9f, -88.7f)
                close()
            }
        }.build()
        return _Bluetooth!!
    }

@Suppress("ObjectPropertyName")
private var _Bluetooth: ImageVector? = null
