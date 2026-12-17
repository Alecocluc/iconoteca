package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CircleCheck: ImageVector
    get() {
        if (_CircleCheck != null) {
            return _CircleCheck!!
        }
        _CircleCheck = ImageVector.Builder(
            name = "CircleCheck",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 512f)
                arcToRelative(256f, 256f, 0f, true, true, 0f, -512f)
                arcToRelative(256f, 256f, 0f, true, true, 0f, 512f)
                close()
                moveTo(374f, 145.7f)
                curveToRelative(-10.7f, -7.8f, -25.7f, -5.4f, -33.5f, 5.3f)
                lineTo(221.1f, 315.2f)
                lineTo(169f, 263.1f)
                curveToRelative(-9.4f, -9.4f, -24.6f, -9.4f, -33.9f, 0f)
                reflectiveCurveToRelative(-9.4f, 24.6f, 0f, 33.9f)
                lineToRelative(72f, 72f)
                curveToRelative(5f, 5f, 11.8f, 7.5f, 18.8f, 7f)
                reflectiveCurveToRelative(13.4f, -4.1f, 17.5f, -9.8f)
                lineTo(379.3f, 179.2f)
                curveToRelative(7.8f, -10.7f, 5.4f, -25.7f, -5.3f, -33.5f)
                close()
            }
        }.build()
        return _CircleCheck!!
    }

@Suppress("ObjectPropertyName")
private var _CircleCheck: ImageVector? = null
