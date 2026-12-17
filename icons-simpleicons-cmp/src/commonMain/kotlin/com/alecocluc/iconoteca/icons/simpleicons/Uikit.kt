package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Uikit: ImageVector
    get() {
        if (_Uikit != null) {
            return _Uikit!!
        }
        _Uikit = ImageVector.Builder(
            name = "Uikit",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.697f, 3.292f)
                lineToRelative(-4.109f, 2.489f)
                lineToRelative(4.738f, 2.696f)
                verticalLineToRelative(7.077f)
                lineToRelative(-6.365f, 3.538f)
                lineToRelative(-6.258f, -3.538f)
                verticalLineToRelative(-5.485f)
                lineTo(1.596f, 7.956f)
                verticalLineTo(18f)
                lineToRelative(10.219f, 6f)
                lineToRelative(10.589f, -6f)
                verticalLineTo(6.002f)
                lineToRelative(-4.707f, -2.71f)
                close()
                moveToRelative(-1.904f, -0.989f)
                lineTo(11.813f, 0f)
                lineTo(7.665f, 2.568f)
                lineToRelative(4.032f, 2.218f)
                lineToRelative(4.096f, -2.483f)
                close()
            }
        }.build()
        return _Uikit!!
    }

@Suppress("ObjectPropertyName")
private var _Uikit: ImageVector? = null
