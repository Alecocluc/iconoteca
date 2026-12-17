package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Alfred: ImageVector
    get() {
        if (_Alfred != null) {
            return _Alfred!!
        }
        _Alfred = ImageVector.Builder(
            name = "Alfred",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(0f, 15.902f)
                curveToRelative(0f, -1.142f, 1.133f, -2.184f, 3f, -2.977f)
                verticalLineToRelative(-1.827f)
                curveToRelative(0f, -4.142f, 4.029f, -7.5f, 9f, -7.5f)
                reflectiveCurveToRelative(9f, 3.358f, 9f, 7.5f)
                verticalLineToRelative(1.827f)
                curveToRelative(1.867f, 0.793f, 3f, 1.835f, 3f, 2.977f)
                curveToRelative(0f, 2.485f, -5.373f, 4.5f, -12f, 4.5f)
                reflectiveCurveToRelative(-12f, -2.015f, -12f, -4.5f)
                close()
            }
        }.build()
        return _Alfred!!
    }

@Suppress("ObjectPropertyName")
private var _Alfred: ImageVector? = null
