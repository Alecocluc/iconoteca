package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CirclePlay: ImageVector
    get() {
        if (_CirclePlay != null) {
            return _CirclePlay!!
        }
        _CirclePlay = ImageVector.Builder(
            name = "CirclePlay",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 256f)
                arcToRelative(256f, 256f, 0f, true, true, 512f, 0f)
                arcToRelative(256f, 256f, 0f, true, true, -512f, 0f)
                close()
                moveTo(188.3f, 147.1f)
                curveToRelative(-7.6f, 4.2f, -12.3f, 12.3f, -12.3f, 20.9f)
                lineToRelative(0f, 176f)
                curveToRelative(0f, 8.7f, 4.7f, 16.7f, 12.3f, 20.9f)
                reflectiveCurveToRelative(16.8f, 4.1f, 24.3f, -0.5f)
                lineToRelative(144f, -88f)
                curveToRelative(7.1f, -4.4f, 11.5f, -12.1f, 11.5f, -20.5f)
                reflectiveCurveToRelative(-4.4f, -16.1f, -11.5f, -20.5f)
                lineToRelative(-144f, -88f)
                curveToRelative(-7.4f, -4.5f, -16.7f, -4.7f, -24.3f, -0.5f)
                close()
            }
        }.build()
        return _CirclePlay!!
    }

@Suppress("ObjectPropertyName")
private var _CirclePlay: ImageVector? = null
