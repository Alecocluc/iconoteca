package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.CreativeCommonsRemix: ImageVector
    get() {
        if (_CreativeCommonsRemix != null) {
            return _CreativeCommonsRemix!!
        }
        _CreativeCommonsRemix = ImageVector.Builder(
            name = "CreativeCommonsRemix",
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
                moveTo(418.1f, 260.4f)
                lineToRelative(4.9f, 2.2f)
                lineToRelative(0f, 70f)
                curveToRelative(-7.2f, 3.6f, -63.4f, 27.5f, -67.3f, 28.8f)
                curveToRelative(-6.5f, -1.8f, -113.7f, -46.8f, -137.3f, -56.2f)
                lineToRelative(-64.2f, 26.6f)
                lineToRelative(-63.3f, -27.5f)
                lineToRelative(0f, -63.8f)
                lineToRelative(59.3f, -24.8f)
                curveToRelative(-0.7f, -0.7f, -0.4f, 5f, -0.4f, -70.4f)
                lineToRelative(67.3f, -29.7f)
                lineToRelative(151.9f, 62.9f)
                lineToRelative(0f, 61.6f)
                lineToRelative(49.1f, 20.3f)
                close()
                moveToRelative(-70.4f, 81.5f)
                lineToRelative(0f, -43.8f)
                lineToRelative(-0.4f, 0f)
                lineToRelative(0f, -1.8f)
                lineToRelative(-113.8f, -46.5f)
                lineToRelative(0f, 45.2f)
                lineToRelative(113.8f, 46.9f)
                lineToRelative(0f, -0.4f)
                lineToRelative(0.4f, 0.4f)
                close()
                moveToRelative(7.5f, -57.6f)
                lineToRelative(39.9f, -16.4f)
                lineToRelative(-36.8f, -15.5f)
                lineToRelative(-39f, 16.4f)
                lineToRelative(35.9f, 15.5f)
                close()
                moveToRelative(52.3f, 38.1f)
                lineToRelative(0f, -43f)
                lineToRelative(-44.3f, 18.6f)
                lineToRelative(0f, 43.4f)
                lineToRelative(44.3f, -19f)
                close()
            }
        }.build()
        return _CreativeCommonsRemix!!
    }

@Suppress("ObjectPropertyName")
private var _CreativeCommonsRemix: ImageVector? = null
