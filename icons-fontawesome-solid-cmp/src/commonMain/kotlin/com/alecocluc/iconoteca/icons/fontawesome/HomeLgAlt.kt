package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HomeLgAlt: ImageVector
    get() {
        if (_HomeLgAlt != null) {
            return _HomeLgAlt!!
        }
        _HomeLgAlt = ImageVector.Builder(
            name = "HomeLgAlt",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(277.8f, 8.6f)
                curveToRelative(-12.3f, -11.4f, -31.3f, -11.4f, -43.5f, 0f)
                lineToRelative(-224f, 208f)
                curveToRelative(-9.6f, 9f, -12.8f, 22.9f, -8f, 35.1f)
                reflectiveCurveTo(18.8f, 272f, 32f, 272f)
                lineToRelative(16f, 0f)
                lineToRelative(0f, 176f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(288f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -176f)
                lineToRelative(16f, 0f)
                curveToRelative(13.2f, 0f, 25f, -8.1f, 29.8f, -20.3f)
                reflectiveCurveToRelative(1.6f, -26.2f, -8f, -35.1f)
                lineToRelative(-224f, -208f)
                close()
                moveTo(240f, 320f)
                lineToRelative(32f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 96f)
                lineToRelative(-128f, 0f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -26.5f, 21.5f, -48f, 48f, -48f)
                close()
            }
        }.build()
        return _HomeLgAlt!!
    }

@Suppress("ObjectPropertyName")
private var _HomeLgAlt: ImageVector? = null
