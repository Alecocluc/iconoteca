package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Paperclip: ImageVector
    get() {
        if (_Paperclip != null) {
            return _Paperclip!!
        }
        _Paperclip = ImageVector.Builder(
            name = "Paperclip",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224.6f, 12.8f)
                curveToRelative(56.2f, -56.2f, 147.4f, -56.2f, 203.6f, 0f)
                reflectiveCurveToRelative(56.2f, 147.4f, 0f, 203.6f)
                lineToRelative(-164f, 164f)
                curveToRelative(-34.4f, 34.4f, -90.1f, 34.4f, -124.5f, 0f)
                reflectiveCurveToRelative(-34.4f, -90.1f, 0f, -124.5f)
                lineTo(292.5f, 103.3f)
                curveToRelative(12.5f, -12.5f, 32.8f, -12.5f, 45.3f, 0f)
                reflectiveCurveToRelative(12.5f, 32.8f, 0f, 45.3f)
                lineTo(185f, 301.3f)
                curveToRelative(-9.4f, 9.4f, -9.4f, 24.6f, 0f, 33.9f)
                reflectiveCurveToRelative(24.6f, 9.4f, 33.9f, 0f)
                lineToRelative(164f, -164f)
                curveToRelative(31.2f, -31.2f, 31.2f, -81.9f, 0f, -113.1f)
                reflectiveCurveToRelative(-81.9f, -31.2f, -113.1f, 0f)
                lineToRelative(-164f, 164f)
                curveToRelative(-53.1f, 53.1f, -53.1f, 139.2f, 0f, 192.3f)
                reflectiveCurveToRelative(139.2f, 53.1f, 192.3f, 0f)
                lineTo(428.3f, 284.3f)
                curveToRelative(12.5f, -12.5f, 32.8f, -12.5f, 45.3f, 0f)
                reflectiveCurveToRelative(12.5f, 32.8f, 0f, 45.3f)
                lineTo(343.4f, 459.6f)
                curveToRelative(-78.1f, 78.1f, -204.7f, 78.1f, -282.8f, 0f)
                reflectiveCurveToRelative(-78.1f, -204.7f, 0f, -282.8f)
                lineToRelative(164f, -164f)
                close()
            }
        }.build()
        return _Paperclip!!
    }

@Suppress("ObjectPropertyName")
private var _Paperclip: ImageVector? = null
