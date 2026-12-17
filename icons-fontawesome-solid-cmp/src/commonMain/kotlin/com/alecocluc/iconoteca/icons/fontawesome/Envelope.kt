package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Envelope: ImageVector
    get() {
        if (_Envelope != null) {
            return _Envelope!!
        }
        _Envelope = ImageVector.Builder(
            name = "Envelope",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(48f, 64f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                curveToRelative(0f, 15.1f, 7.1f, 29.3f, 19.2f, 38.4f)
                lineToRelative(208f, 156f)
                curveToRelative(17.1f, 12.8f, 40.5f, 12.8f, 57.6f, 0f)
                lineToRelative(208f, -156f)
                curveToRelative(12.1f, -9.1f, 19.2f, -23.3f, 19.2f, -38.4f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineTo(48f, 64f)
                close()
                moveTo(0f, 196f)
                lineTo(0f, 384f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(384f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -188f)
                lineToRelative(-198.4f, 148.8f)
                curveToRelative(-34.1f, 25.6f, -81.1f, 25.6f, -115.2f, 0f)
                lineTo(0f, 196f)
                close()
            }
        }.build()
        return _Envelope!!
    }

@Suppress("ObjectPropertyName")
private var _Envelope: ImageVector? = null
