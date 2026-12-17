package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Copy: ImageVector
    get() {
        if (_Copy != null) {
            return _Copy!!
        }
        _Copy = ImageVector.Builder(
            name = "Copy",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 0f)
                curveToRelative(-35.3f, 0f, -64f, 28.7f, -64f, 64f)
                lineToRelative(0f, 256f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(192f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -200.6f)
                curveToRelative(0f, -17.4f, -7.1f, -34.1f, -19.7f, -46.2f)
                lineTo(370.6f, 17.8f)
                curveTo(358.7f, 6.4f, 342.8f, 0f, 326.3f, 0f)
                lineTo(192f, 0f)
                close()
                moveTo(64f, 128f)
                curveToRelative(-35.3f, 0f, -64f, 28.7f, -64f, 64f)
                lineTo(0f, 448f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(192f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -16f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, 16f)
                lineToRelative(-192f, 0f)
                lineToRelative(0f, -256f)
                lineToRelative(16f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(-16f, 0f)
                close()
            }
        }.build()
        return _Copy!!
    }

@Suppress("ObjectPropertyName")
private var _Copy: ImageVector? = null
