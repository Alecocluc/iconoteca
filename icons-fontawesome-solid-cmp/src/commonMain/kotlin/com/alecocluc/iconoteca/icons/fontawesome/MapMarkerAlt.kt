package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.MapMarkerAlt: ImageVector
    get() {
        if (_MapMarkerAlt != null) {
            return _MapMarkerAlt!!
        }
        _MapMarkerAlt = ImageVector.Builder(
            name = "MapMarkerAlt",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 188.6f)
                curveTo(0f, 84.4f, 86f, 0f, 192f, 0f)
                reflectiveCurveTo(384f, 84.4f, 384f, 188.6f)
                curveToRelative(0f, 119.3f, -120.2f, 262.3f, -170.4f, 316.8f)
                curveToRelative(-11.8f, 12.8f, -31.5f, 12.8f, -43.3f, 0f)
                curveToRelative(-50.2f, -54.5f, -170.4f, -197.5f, -170.4f, -316.8f)
                close()
                moveTo(192f, 256f)
                arcToRelative(64f, 64f, 0f, true, false, 0f, -128f)
                arcToRelative(64f, 64f, 0f, true, false, 0f, 128f)
                close()
            }
        }.build()
        return _MapMarkerAlt!!
    }

@Suppress("ObjectPropertyName")
private var _MapMarkerAlt: ImageVector? = null
