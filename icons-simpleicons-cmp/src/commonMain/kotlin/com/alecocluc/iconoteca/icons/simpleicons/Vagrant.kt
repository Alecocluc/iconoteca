package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Vagrant: ImageVector
    get() {
        if (_Vagrant != null) {
            return _Vagrant!!
        }
        _Vagrant = ImageVector.Builder(
            name = "Vagrant",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.556f, 0f)
                lineTo(0.392f, 1.846f)
                verticalLineTo(4.11f)
                lineToRelative(7.124f, 17.3f)
                lineTo(11.998f, 24f)
                lineToRelative(4.523f, -2.611f)
                lineToRelative(7.083f, -17.345f)
                verticalLineTo(1.848f)
                lineToRelative(0.004f, -0.002f)
                lineTo(20.44f, 0f)
                lineToRelative(-5.274f, 3.087f)
                verticalLineToRelative(2.111f)
                lineToRelative(-3.168f, 7.384f)
                lineToRelative(-3.164f, -7.384f)
                verticalLineTo(3.109f)
                lineToRelative(-0.017f, -0.008f)
                lineToRelative(0.017f, -0.01f)
                close()
            }
        }.build()
        return _Vagrant!!
    }

@Suppress("ObjectPropertyName")
private var _Vagrant: ImageVector? = null
