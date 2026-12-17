package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Roblox: ImageVector
    get() {
        if (_Roblox != null) {
            return _Roblox!!
        }
        _Roblox = ImageVector.Builder(
            name = "Roblox",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.926f, 23.998f)
                lineTo(0f, 18.892f)
                lineTo(5.075f, 0.002f)
                lineTo(24f, 5.108f)
                close()
                moveTo(15.348f, 10.09f)
                lineToRelative(-5.282f, -1.453f)
                lineToRelative(-1.414f, 5.273f)
                lineToRelative(5.282f, 1.453f)
                close()
            }
        }.build()
        return _Roblox!!
    }

@Suppress("ObjectPropertyName")
private var _Roblox: ImageVector? = null
