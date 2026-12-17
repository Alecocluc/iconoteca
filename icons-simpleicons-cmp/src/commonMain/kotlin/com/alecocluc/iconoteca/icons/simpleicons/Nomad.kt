package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Nomad: ImageVector
    get() {
        if (_Nomad != null) {
            return _Nomad!!
        }
        _Nomad = ImageVector.Builder(
            name = "Nomad",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12.004f, 0f)
                lineToRelative(-10.4f, 6f)
                verticalLineToRelative(12f)
                lineToRelative(10.392f, 6f)
                lineToRelative(10.4f, -6f)
                verticalLineTo(6f)
                lineTo(12.004f, 0f)
                close()
                moveToRelative(4.639f, 13.204f)
                lineToRelative(-2.77f, 1.6f)
                lineToRelative(-3.347f, -1.832f)
                verticalLineToRelative(3.826f)
                lineToRelative(-3.144f, 1.995f)
                verticalLineTo(10.8f)
                lineTo(9.88f, 9.272f)
                lineToRelative(3.462f, 1.823f)
                verticalLineTo(7.191f)
                lineToRelative(3.301f, -1.984f)
                verticalLineToRelative(7.997f)
                close()
            }
        }.build()
        return _Nomad!!
    }

@Suppress("ObjectPropertyName")
private var _Nomad: ImageVector? = null
