package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.NightlightRound: ImageVector
    get() {
        if (_NightlightRound != null) {
            return _NightlightRound!!
        }
        _NightlightRound = ImageVector.Builder(
            name = "NightlightRound",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 22f)
                horizontalLineToRelative(0.21f)
                curveToRelative(0.84f, -0.02f, 1.12f, -1.11f, 0.41f, -1.56f)
                arcToRelative(9.99f, 9.99f, 0f, false, true, -4.63f, -8.43f)
                curveToRelative(0f, -3.55f, 1.85f, -6.66f, 4.63f, -8.44f)
                curveToRelative(0.7f, -0.45f, 0.44f, -1.54f, -0.39f, -1.56f)
                horizontalLineToRelative(-0.13f)
                curveToRelative(-4.9f, -0.05f, -9.21f, 3.53f, -9.98f, 8.37f)
                curveTo(4.64f, 16.61f, 9.45f, 22f, 15.5f, 22f)
                close()
            }
        }.build()
        return _NightlightRound!!
    }

@Suppress("ObjectPropertyName")
private var _NightlightRound: ImageVector? = null
