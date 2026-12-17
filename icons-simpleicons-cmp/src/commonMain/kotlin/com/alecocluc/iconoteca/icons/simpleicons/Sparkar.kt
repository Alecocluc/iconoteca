package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Sparkar: ImageVector
    get() {
        if (_Sparkar != null) {
            return _Sparkar!!
        }
        _Sparkar = ImageVector.Builder(
            name = "Sparkar",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.199f, 20.001f)
                lineTo(20.801f, 12f)
                verticalLineToRelative(8.001f)
                lineTo(11.999f, 24f)
                lineToRelative(-8.8f, -3.999f)
                close()
                moveToRelative(8.8f, 3.999f)
                close()
                moveToRelative(-0.001f, -24f)
                lineTo(3.199f, 3.999f)
                verticalLineTo(12f)
                lineToRelative(17.602f, -8.001f)
                lineTo(11.998f, 0f)
                close()
                moveTo(3.803f, 12.275f)
                lineToRelative(7.592f, 3.453f)
                lineToRelative(8.803f, -4.002f)
                lineToRelative(-7.594f, -3.45f)
                lineToRelative(-8.801f, 3.999f)
                close()
            }
        }.build()
        return _Sparkar!!
    }

@Suppress("ObjectPropertyName")
private var _Sparkar: ImageVector? = null
