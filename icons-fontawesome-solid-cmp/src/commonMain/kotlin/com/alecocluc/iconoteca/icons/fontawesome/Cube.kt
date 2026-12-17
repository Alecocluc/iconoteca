package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Cube: ImageVector
    get() {
        if (_Cube != null) {
            return _Cube!!
        }
        _Cube = ImageVector.Builder(
            name = "Cube",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224.3f, -2.5f)
                curveToRelative(19.8f, -11.4f, 44.2f, -11.4f, 64f, 0f)
                lineTo(464.2f, 99f)
                curveToRelative(19.8f, 11.4f, 32f, 32.6f, 32f, 55.4f)
                lineToRelative(0f, 203f)
                curveToRelative(0f, 22.9f, -12.2f, 44f, -32f, 55.4f)
                lineTo(288.3f, 514.5f)
                curveToRelative(-19.8f, 11.4f, -44.2f, 11.4f, -64f, 0f)
                lineTo(48.5f, 413f)
                curveToRelative(-19.8f, -11.4f, -32f, -32.6f, -32f, -55.4f)
                lineToRelative(0f, -203f)
                curveToRelative(0f, -22.9f, 12.2f, -44f, 32f, -55.4f)
                lineTo(224.3f, -2.5f)
                close()
                moveToRelative(207.8f, 360f)
                lineToRelative(0f, -166.1f)
                lineToRelative(-143.8f, 83f)
                lineToRelative(0f, 166.1f)
                lineToRelative(143.8f, -83f)
                close()
            }
        }.build()
        return _Cube!!
    }

@Suppress("ObjectPropertyName")
private var _Cube: ImageVector? = null
