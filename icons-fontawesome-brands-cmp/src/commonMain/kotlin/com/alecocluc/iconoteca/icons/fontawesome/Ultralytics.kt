package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Ultralytics: ImageVector
    get() {
        if (_Ultralytics != null) {
            return _Ultralytics!!
        }
        _Ultralytics = ImageVector.Builder(
            name = "Ultralytics",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(391.4f, 39.7f)
                curveToRelative(65.8f, -0.2f, 118.6f, 51.8f, 120.4f, 116.6f)
                curveToRelative(0.7f, 26.4f, -1.5f, 54.1f, -3.8f, 74.1f)
                curveToRelative(-17.2f, 148.6f, -122.4f, 242f, -252.4f, 242f)
                curveToRelative(-95.4f, -0.1f, -179.4f, -52.7f, -223.2f, -130.6f)
                curveToRelative(24.4f, 17.4f, 54.5f, 27.4f, 87.6f, 27.4f)
                curveToRelative(83.2f, 0.1f, 151.4f, -67.4f, 151.2f, -150f)
                lineToRelative(0.1f, -60.6f)
                curveToRelative(-0.2f, -65.7f, 53.9f, -119f, 120.1f, -118.9f)
                close()
                moveTo(119.9f, 100.2f)
                curveToRelative(66.2f, 0f, 119.9f, 53.3f, 119.9f, 119f)
                reflectiveCurveTo(186.1f, 338.3f, 119.9f, 338.3f)
                reflectiveCurveTo(0f, 285f, 0f, 219.3f)
                curveToRelative(0f, -65.7f, 53.7f, -119f, 119.9f, -119f)
                close()
            }
        }.build()
        return _Ultralytics!!
    }

@Suppress("ObjectPropertyName")
private var _Ultralytics: ImageVector? = null
