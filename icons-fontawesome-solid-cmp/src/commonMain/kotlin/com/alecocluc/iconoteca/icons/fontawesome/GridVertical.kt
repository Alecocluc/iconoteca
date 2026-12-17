package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.GridVertical: ImageVector
    get() {
        if (_GridVertical != null) {
            return _GridVertical!!
        }
        _GridVertical = ImageVector.Builder(
            name = "GridVertical",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 40f)
                curveToRelative(0f, -22.1f, -17.9f, -40f, -40f, -40f)
                lineTo(40f, 0f)
                curveTo(17.9f, 0f, 0f, 17.9f, 0f, 40f)
                lineTo(0f, 88f)
                curveToRelative(0f, 22.1f, 17.9f, 40f, 40f, 40f)
                lineToRelative(48f, 0f)
                curveToRelative(22.1f, 0f, 40f, -17.9f, 40f, -40f)
                lineToRelative(0f, -48f)
                close()
                moveToRelative(0f, 192f)
                curveToRelative(0f, -22.1f, -17.9f, -40f, -40f, -40f)
                lineToRelative(-48f, 0f)
                curveToRelative(-22.1f, 0f, -40f, 17.9f, -40f, 40f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 22.1f, 17.9f, 40f, 40f, 40f)
                lineToRelative(48f, 0f)
                curveToRelative(22.1f, 0f, 40f, -17.9f, 40f, -40f)
                lineToRelative(0f, -48f)
                close()
                moveTo(0f, 424f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 22.1f, 17.9f, 40f, 40f, 40f)
                lineToRelative(48f, 0f)
                curveToRelative(22.1f, 0f, 40f, -17.9f, 40f, -40f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -22.1f, -17.9f, -40f, -40f, -40f)
                lineToRelative(-48f, 0f)
                curveToRelative(-22.1f, 0f, -40f, 17.9f, -40f, 40f)
                close()
                moveTo(320f, 40f)
                curveToRelative(0f, -22.1f, -17.9f, -40f, -40f, -40f)
                lineTo(232f, 0f)
                curveToRelative(-22.1f, 0f, -40f, 17.9f, -40f, 40f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 22.1f, 17.9f, 40f, 40f, 40f)
                lineToRelative(48f, 0f)
                curveToRelative(22.1f, 0f, 40f, -17.9f, 40f, -40f)
                lineToRelative(0f, -48f)
                close()
                moveTo(192f, 232f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 22.1f, 17.9f, 40f, 40f, 40f)
                lineToRelative(48f, 0f)
                curveToRelative(22.1f, 0f, 40f, -17.9f, 40f, -40f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -22.1f, -17.9f, -40f, -40f, -40f)
                lineToRelative(-48f, 0f)
                curveToRelative(-22.1f, 0f, -40f, 17.9f, -40f, 40f)
                close()
                moveTo(320f, 424f)
                curveToRelative(0f, -22.1f, -17.9f, -40f, -40f, -40f)
                lineToRelative(-48f, 0f)
                curveToRelative(-22.1f, 0f, -40f, 17.9f, -40f, 40f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 22.1f, 17.9f, 40f, 40f, 40f)
                lineToRelative(48f, 0f)
                curveToRelative(22.1f, 0f, 40f, -17.9f, 40f, -40f)
                lineToRelative(0f, -48f)
                close()
            }
        }.build()
        return _GridVertical!!
    }

@Suppress("ObjectPropertyName")
private var _GridVertical: ImageVector? = null
