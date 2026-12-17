package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Tag: ImageVector
    get() {
        if (_Tag != null) {
            return _Tag!!
        }
        _Tag = ImageVector.Builder(
            name = "Tag",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32.5f, 96f)
                lineToRelative(0f, 149.5f)
                curveToRelative(0f, 17f, 6.7f, 33.3f, 18.7f, 45.3f)
                lineToRelative(192f, 192f)
                curveToRelative(25f, 25f, 65.5f, 25f, 90.5f, 0f)
                lineTo(483.2f, 333.3f)
                curveToRelative(25f, -25f, 25f, -65.5f, 0f, -90.5f)
                lineToRelative(-192f, -192f)
                curveTo(279.2f, 38.7f, 263f, 32f, 246f, 32f)
                lineTo(96.5f, 32f)
                curveToRelative(-35.3f, 0f, -64f, 28.7f, -64f, 64f)
                close()
                moveToRelative(112f, 16f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                close()
            }
        }.build()
        return _Tag!!
    }

@Suppress("ObjectPropertyName")
private var _Tag: ImageVector? = null
