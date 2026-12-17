package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.CreativeCommonsNd: ImageVector
    get() {
        if (_CreativeCommonsNd != null) {
            return _CreativeCommonsNd!!
        }
        _CreativeCommonsNd = ImageVector.Builder(
            name = "CreativeCommonsNd",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(255.6f, 8f)
                curveTo(397.4f, 8f, 504f, 118.1f, 504f, 256f)
                curveTo(504f, 403.1f, 385.5f, 504f, 255.6f, 504f)
                curveTo(121.6f, 504f, 8f, 394.5f, 8f, 256f)
                curveTo(8f, 123.1f, 112.7f, 8f, 255.6f, 8f)
                close()
                moveToRelative(0.8f, 44.7f)
                curveToRelative(-118.2f, 0f, -203.7f, 97.9f, -203.7f, 203.3f)
                curveToRelative(0f, 109.8f, 91.2f, 202.8f, 203.7f, 202.8f)
                curveToRelative(103.2f, 0f, 202.8f, -81.1f, 202.8f, -202.8f)
                curveToRelative(0.1f, -113.8f, -90.2f, -203.3f, -202.8f, -203.3f)
                close()
                moveToRelative(94f, 144.3f)
                lineToRelative(0f, 42.5f)
                lineToRelative(-180.3f, 0f)
                lineToRelative(0f, -42.5f)
                lineToRelative(180.3f, 0f)
                close()
                moveToRelative(0f, 79.8f)
                lineToRelative(0f, 42.5f)
                lineToRelative(-180.3f, 0f)
                lineToRelative(0f, -42.5f)
                lineToRelative(180.3f, 0f)
                close()
            }
        }.build()
        return _CreativeCommonsNd!!
    }

@Suppress("ObjectPropertyName")
private var _CreativeCommonsNd: ImageVector? = null
