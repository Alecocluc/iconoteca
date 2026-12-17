package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.CreativeCommonsShare: ImageVector
    get() {
        if (_CreativeCommonsShare != null) {
            return _CreativeCommonsShare!!
        }
        _CreativeCommonsShare = ImageVector.Builder(
            name = "CreativeCommonsShare",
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
                moveToRelative(101f, 132.4f)
                curveToRelative(7.8f, 0f, 13.7f, 6.1f, 13.7f, 13.7f)
                lineToRelative(0f, 182.5f)
                curveToRelative(0f, 7.7f, -6.1f, 13.7f, -13.7f, 13.7f)
                lineToRelative(-135.1f, 0f)
                curveToRelative(-7.7f, 0f, -13.7f, -6f, -13.7f, -13.7f)
                lineToRelative(0f, -54f)
                lineToRelative(-54f, 0f)
                curveToRelative(-7.8f, 0f, -13.7f, -6f, -13.7f, -13.7f)
                lineToRelative(0f, -182.5f)
                curveToRelative(0f, -8.2f, 6.6f, -12.7f, 12.4f, -13.7f)
                lineToRelative(136.4f, 0f)
                curveToRelative(7.7f, 0f, 13.7f, 6f, 13.7f, 13.7f)
                lineToRelative(0f, 54f)
                lineToRelative(54f, 0f)
                close()
                moveTo(167.9f, 300.3f)
                lineToRelative(40.7f, 0f)
                lineToRelative(0f, -101.4f)
                curveToRelative(0f, -7.4f, 5.8f, -12.6f, 12f, -13.7f)
                lineToRelative(55.8f, 0f)
                lineToRelative(0f, -40.3f)
                lineToRelative(-108.5f, 0f)
                lineToRelative(0f, 155.4f)
                close()
                moveToRelative(176.2f, -88.1f)
                lineToRelative(-108.5f, 0f)
                lineToRelative(0f, 155.4f)
                lineToRelative(108.5f, 0f)
                lineToRelative(0f, -155.4f)
                close()
            }
        }.build()
        return _CreativeCommonsShare!!
    }

@Suppress("ObjectPropertyName")
private var _CreativeCommonsShare: ImageVector? = null
