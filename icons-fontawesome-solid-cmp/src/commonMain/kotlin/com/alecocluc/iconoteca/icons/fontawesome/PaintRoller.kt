package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PaintRoller: ImageVector
    get() {
        if (_PaintRoller != null) {
            return _PaintRoller!!
        }
        _PaintRoller = ImageVector.Builder(
            name = "PaintRoller",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 64f)
                curveTo(0f, 28.7f, 28.7f, 0f, 64f, 0f)
                lineTo(352f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(16f, 0f)
                curveToRelative(44.2f, 0f, 80f, 35.8f, 80f, 80f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 44.2f, -35.8f, 80f, -80f, 80f)
                lineToRelative(-160f, 0f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 18.7f)
                curveToRelative(18.6f, 6.6f, 32f, 24.4f, 32f, 45.3f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineToRelative(-32f, 0f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -20.9f, 13.4f, -38.7f, 32f, -45.3f)
                lineToRelative(0f, -18.7f)
                curveToRelative(0f, -44.2f, 35.8f, -80f, 80f, -80f)
                lineToRelative(160f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineToRelative(-16f, 0f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 192f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 64f)
                close()
            }
        }.build()
        return _PaintRoller!!
    }

@Suppress("ObjectPropertyName")
private var _PaintRoller: ImageVector? = null
