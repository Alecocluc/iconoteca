package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Reverbnation: ImageVector
    get() {
        if (_Reverbnation != null) {
            return _Reverbnation!!
        }
        _Reverbnation = ImageVector.Builder(
            name = "Reverbnation",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 9.324f)
                lineToRelative(-9.143f, -0.03f)
                lineTo(11.971f, 0.57f)
                lineTo(9.143f, 9.294f)
                lineTo(0f, 9.324f)
                horizontalLineToRelative(0.031f)
                lineToRelative(7.367f, 5.355f)
                lineToRelative(-2.855f, 8.749f)
                horizontalLineToRelative(0.029f)
                lineToRelative(7.459f, -5.386f)
                lineToRelative(7.396f, 5.386f)
                lineToRelative(-2.855f, -8.73f)
                lineTo(24f, 9.315f)
            }
        }.build()
        return _Reverbnation!!
    }

@Suppress("ObjectPropertyName")
private var _Reverbnation: ImageVector? = null
