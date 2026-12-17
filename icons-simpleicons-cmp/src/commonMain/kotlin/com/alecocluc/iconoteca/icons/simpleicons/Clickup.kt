package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Clickup: ImageVector
    get() {
        if (_Clickup != null) {
            return _Clickup!!
        }
        _Clickup = ImageVector.Builder(
            name = "Clickup",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 18.439f)
                lineToRelative(3.69f, -2.828f)
                curveToRelative(1.961f, 2.56f, 4.044f, 3.739f, 6.363f, 3.739f)
                curveToRelative(2.307f, 0f, 4.33f, -1.166f, 6.203f, -3.704f)
                lineTo(22f, 18.405f)
                curveTo(19.298f, 22.065f, 15.941f, 24f, 12.053f, 24f)
                curveTo(8.178f, 24f, 4.788f, 22.078f, 2f, 18.439f)
                close()
                moveTo(12.04f, 6.15f)
                lineToRelative(-6.568f, 5.66f)
                lineToRelative(-3.036f, -3.52f)
                lineTo(12.055f, 0f)
                lineToRelative(9.543f, 8.296f)
                lineToRelative(-3.05f, 3.509f)
                close()
            }
        }.build()
        return _Clickup!!
    }

@Suppress("ObjectPropertyName")
private var _Clickup: ImageVector? = null
