package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Box: ImageVector
    get() {
        if (_Box != null) {
            return _Box!!
        }
        _Box = ImageVector.Builder(
            name = "Box",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(335.1f, 16f)
                curveToRelative(20.7f, 0f, 40.1f, 10f, 52.1f, 26.8f)
                lineToRelative(48.9f, 68.5f)
                curveToRelative(7.7f, 10.8f, 11.9f, 23.9f, 11.9f, 37.2f)
                lineTo(448f, 416f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineToRelative(-320f, 0f)
                lineToRelative(-6.5f, -0.3f)
                curveTo(25.2f, 476.4f, 0f, 449.1f, 0f, 416f)
                lineTo(0f, 148.5f)
                curveToRelative(0f, -11.7f, 3.2f, -23.1f, 9.2f, -33f)
                lineToRelative(2.7f, -4.2f)
                lineToRelative(48.9f, -68.5f)
                curveToRelative(10.5f, -14.7f, 26.7f, -24.2f, 44.4f, -26.3f)
                lineToRelative(7.7f, -0.5f)
                lineToRelative(222.1f, 0f)
                close()
                moveTo(248f, 128f)
                lineToRelative(121.3f, 0f)
                lineToRelative(-34.3f, -48f)
                lineToRelative(-87.1f, 0f)
                lineToRelative(0f, 48f)
                close()
                moveTo(78.7f, 128f)
                lineToRelative(121.3f, 0f)
                lineToRelative(0f, -48f)
                lineToRelative(-87.1f, 0f)
                lineToRelative(-34.3f, 48f)
                close()
            }
        }.build()
        return _Box!!
    }

@Suppress("ObjectPropertyName")
private var _Box: ImageVector? = null
