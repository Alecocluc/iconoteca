package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.GooglePlusG: ImageVector
    get() {
        if (_GooglePlusG != null) {
            return _GooglePlusG!!
        }
        _GooglePlusG = ImageVector.Builder(
            name = "GooglePlusG",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(386.3f, 228.5f)
                curveToRelative(1.8f, 9.7f, 3.1f, 19.4f, 3.1f, 32f)
                curveToRelative(0f, 109.8f, -73.6f, 187.5f, -184.4f, 187.5f)
                curveToRelative(-106.1f, 0f, -192f, -85.9f, -192f, -192f)
                reflectiveCurveTo(98.9f, 64f, 205f, 64f)
                curveToRelative(51.9f, 0f, 95.1f, 18.9f, 128.6f, 50.3f)
                lineToRelative(-52.1f, 50f)
                curveToRelative(-14.1f, -13.6f, -39f, -29.6f, -76.5f, -29.6f)
                curveToRelative(-65.5f, 0f, -118.9f, 54.2f, -118.9f, 121.3f)
                reflectiveCurveTo(139.5f, 377.3f, 205f, 377.3f)
                curveToRelative(76f, 0f, 104.5f, -54.7f, 109f, -82.8f)
                lineToRelative(-109f, 0f)
                lineToRelative(0f, -66f)
                lineToRelative(181.3f, 0f)
                lineToRelative(0f, 0f)
                close()
                moveToRelative(185.4f, 6.4f)
                lineToRelative(0f, -55.7f)
                lineToRelative(-56f, 0f)
                lineToRelative(0f, 55.7f)
                lineToRelative(-55.7f, 0f)
                lineToRelative(0f, 56f)
                lineToRelative(55.7f, 0f)
                lineToRelative(0f, 55.7f)
                lineToRelative(56f, 0f)
                lineToRelative(0f, -55.7f)
                lineToRelative(55.7f, 0f)
                lineToRelative(0f, -56f)
                lineToRelative(-55.7f, 0f)
                close()
            }
        }.build()
        return _GooglePlusG!!
    }

@Suppress("ObjectPropertyName")
private var _GooglePlusG: ImageVector? = null
