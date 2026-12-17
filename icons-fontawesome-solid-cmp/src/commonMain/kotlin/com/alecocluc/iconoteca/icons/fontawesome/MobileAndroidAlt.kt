package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.MobileAndroidAlt: ImageVector
    get() {
        if (_MobileAndroidAlt != null) {
            return _MobileAndroidAlt!!
        }
        _MobileAndroidAlt = ImageVector.Builder(
            name = "MobileAndroidAlt",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 64f)
                curveTo(16f, 28.7f, 44.7f, 0f, 80f, 0f)
                lineTo(304f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 384f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(80f, 512f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(16f, 64f)
                close()
                moveTo(128f, 440f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                lineToRelative(80f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-80f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                close()
                moveTo(304f, 64f)
                lineToRelative(-224f, 0f)
                lineToRelative(0f, 304f)
                lineToRelative(224f, 0f)
                lineToRelative(0f, -304f)
                close()
            }
        }.build()
        return _MobileAndroidAlt!!
    }

@Suppress("ObjectPropertyName")
private var _MobileAndroidAlt: ImageVector? = null
