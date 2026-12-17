package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.Comment: ImageVector
    get() {
        if (_Comment != null) {
            return _Comment!!
        }
        _Comment = ImageVector.Builder(
            name = "Comment",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(51.9f, 384.9f)
                curveTo(19.3f, 344.6f, 0f, 294.4f, 0f, 240f)
                curveTo(0f, 107.5f, 114.6f, 0f, 256f, 0f)
                reflectiveCurveTo(512f, 107.5f, 512f, 240f)
                reflectiveCurveTo(397.4f, 480f, 256f, 480f)
                curveToRelative(-36.5f, 0f, -71.2f, -7.2f, -102.6f, -20f)
                lineTo(37f, 509.9f)
                curveToRelative(-3.7f, 1.6f, -7.5f, 2.1f, -11.5f, 2.1f)
                curveToRelative(-14.1f, 0f, -25.5f, -11.4f, -25.5f, -25.5f)
                curveToRelative(0f, -4.3f, 1.1f, -8.5f, 3.1f, -12.2f)
                lineToRelative(48.8f, -89.4f)
                close()
                moveToRelative(37.3f, -30.2f)
                curveToRelative(12.2f, 15.1f, 14.1f, 36.1f, 4.8f, 53.2f)
                lineToRelative(-18f, 33.1f)
                lineToRelative(58.5f, -25.1f)
                curveToRelative(11.8f, -5.1f, 25.2f, -5.2f, 37.1f, -0.3f)
                curveToRelative(25.7f, 10.5f, 54.2f, 16.4f, 84.3f, 16.4f)
                curveToRelative(117.8f, 0f, 208f, -88.8f, 208f, -192f)
                reflectiveCurveTo(373.8f, 48f, 256f, 48f)
                reflectiveCurveTo(48f, 136.8f, 48f, 240f)
                curveToRelative(0f, 42.8f, 15.1f, 82.4f, 41.2f, 114.7f)
                close()
            }
        }.build()
        return _Comment!!
    }

@Suppress("ObjectPropertyName")
private var _Comment: ImageVector? = null
