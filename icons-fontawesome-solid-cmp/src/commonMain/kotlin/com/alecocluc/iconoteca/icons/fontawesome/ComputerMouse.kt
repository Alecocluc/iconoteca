package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ComputerMouse: ImageVector
    get() {
        if (_ComputerMouse != null) {
            return _ComputerMouse!!
        }
        _ComputerMouse = ImageVector.Builder(
            name = "ComputerMouse",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 192f)
                lineToRelative(168f, 0f)
                lineToRelative(0f, -192f)
                lineToRelative(-8f, 0f)
                curveTo(71.6f, 0f, 0f, 71.6f, 0f, 160f)
                lineToRelative(0f, 32f)
                close()
                moveToRelative(0f, 48f)
                lineTo(0f, 352f)
                curveToRelative(0f, 88.4f, 71.6f, 160f, 160f, 160f)
                lineToRelative(64f, 0f)
                curveToRelative(88.4f, 0f, 160f, -71.6f, 160f, -160f)
                lineToRelative(0f, -112f)
                lineToRelative(-384f, 0f)
                close()
                moveToRelative(384f, -48f)
                lineToRelative(0f, -32f)
                curveTo(384f, 71.6f, 312.4f, 0f, 224f, 0f)
                lineToRelative(-8f, 0f)
                lineToRelative(0f, 192f)
                lineToRelative(168f, 0f)
                close()
            }
        }.build()
        return _ComputerMouse!!
    }

@Suppress("ObjectPropertyName")
private var _ComputerMouse: ImageVector? = null
