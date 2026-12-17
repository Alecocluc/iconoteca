package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.CreativeCommons: ImageVector
    get() {
        if (_CreativeCommons != null) {
            return _CreativeCommons!!
        }
        _CreativeCommons = ImageVector.Builder(
            name = "CreativeCommons",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(253.8f, 214.9f)
                lineToRelative(-33.2f, 17.3f)
                curveToRelative(-9.4f, -19.6f, -25.2f, -19.9f, -27.5f, -19.9f)
                curveToRelative(-22.1f, 0f, -33.2f, 14.6f, -33.2f, 43.8f)
                curveToRelative(0f, 23.6f, 9.2f, 43.8f, 33.2f, 43.8f)
                curveToRelative(14.5f, 0f, 24.6f, -7.1f, 30.6f, -21.3f)
                lineToRelative(30.6f, 15.5f)
                curveToRelative(-6.2f, 11.5f, -25.7f, 39f, -65.1f, 39f)
                curveToRelative(-22.6f, 0f, -74f, -10.3f, -74f, -77f)
                curveToRelative(0f, -58.7f, 43f, -77.1f, 72.6f, -77.1f)
                curveToRelative(30.7f, 0f, 52.7f, 11.9f, 66f, 35.9f)
                close()
                moveToRelative(143f, 0f)
                lineToRelative(-32.8f, 17.3f)
                curveToRelative(-9.5f, -19.8f, -25.7f, -19.9f, -27.9f, -19.9f)
                curveToRelative(-22.1f, 0f, -33.2f, 14.6f, -33.2f, 43.8f)
                curveToRelative(0f, 23.5f, 9.2f, 43.8f, 33.2f, 43.8f)
                curveToRelative(14.4f, 0f, 24.6f, -7.1f, 30.5f, -21.3f)
                lineToRelative(31f, 15.5f)
                curveToRelative(-2.1f, 3.8f, -21.4f, 39f, -65.1f, 39f)
                curveToRelative(-22.7f, 0f, -74f, -9.9f, -74f, -77f)
                curveToRelative(0f, -58.7f, 43f, -77.1f, 72.6f, -77.1f)
                curveToRelative(30.7f, 0f, 52.6f, 11.9f, 65.6f, 35.9f)
                close()
                moveTo(255.6f, 8f)
                curveTo(112.7f, 8f, 8f, 123.1f, 8f, 256.1f)
                curveTo(8f, 394.5f, 121.6f, 504.1f, 255.6f, 504.1f)
                curveTo(385.5f, 504.1f, 504f, 403.2f, 504f, 256.1f)
                curveTo(504f, 118.2f, 397.4f, 8f, 255.6f, 8f)
                close()
                moveToRelative(0.9f, 450.8f)
                curveToRelative(-112.5f, 0f, -203.7f, -93f, -203.7f, -202.8f)
                curveToRelative(0f, -105.4f, 85.4f, -203.3f, 203.7f, -203.3f)
                curveToRelative(112.5f, 0f, 202.8f, 89.5f, 202.8f, 203.3f)
                curveToRelative(0f, 121.7f, -99.7f, 202.8f, -202.8f, 202.8f)
                close()
            }
        }.build()
        return _CreativeCommons!!
    }

@Suppress("ObjectPropertyName")
private var _CreativeCommons: ImageVector? = null
