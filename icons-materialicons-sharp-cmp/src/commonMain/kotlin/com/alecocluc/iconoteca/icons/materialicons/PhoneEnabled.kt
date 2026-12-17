package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.PhoneEnabled: ImageVector
    get() {
        if (_PhoneEnabled != null) {
            return _PhoneEnabled!!
        }
        _PhoneEnabled = ImageVector.Builder(
            name = "PhoneEnabled",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(3f, 15.46f)
                lineToRelative(5.27f, -0.61f)
                lineToRelative(2.52f, 2.52f)
                curveToRelative(2.83f, -1.44f, 5.15f, -3.75f, 6.59f, -6.59f)
                lineToRelative(-2.53f, -2.53f)
                lineToRelative(0.61f, -5.25f)
                horizontalLineToRelative(5.51f)
                curveTo(21.55f, 13.18f, 13.18f, 21.55f, 3f, 20.97f)
                verticalLineToRelative(-5.51f)
                close()
            }
        }.build()
        return _PhoneEnabled!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneEnabled: ImageVector? = null
