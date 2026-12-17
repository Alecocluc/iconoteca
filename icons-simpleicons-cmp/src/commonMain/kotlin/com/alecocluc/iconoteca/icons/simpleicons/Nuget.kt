package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Nuget: ImageVector
    get() {
        if (_Nuget != null) {
            return _Nuget!!
        }
        _Nuget = ImageVector.Builder(
            name = "Nuget",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.998f, 0.342f)
                arcToRelative(1.997f, 1.997f, 0f, true, false, 0f, 3.995f)
                arcToRelative(1.997f, 1.997f, 0f, false, false, 0f, -3.995f)
                close()
                moveToRelative(9.18f, 4.34f)
                arcToRelative(6.156f, 6.156f, 0f, false, false, -6.153f, 6.155f)
                verticalLineToRelative(6.667f)
                curveToRelative(0f, 3.4f, 2.756f, 6.154f, 6.154f, 6.154f)
                horizontalLineToRelative(6.667f)
                curveToRelative(3.4f, 0f, 6.154f, -2.755f, 6.154f, -6.154f)
                verticalLineToRelative(-6.667f)
                arcToRelative(6.154f, 6.154f, 0f, false, false, -6.154f, -6.155f)
                close()
                moveToRelative(-1.477f, 2.8f)
                arcToRelative(2.496f, 2.496f, 0f, true, true, 0f, 4.993f)
                arcToRelative(2.496f, 2.496f, 0f, false, true, 0f, -4.993f)
                close()
                moveToRelative(7.968f, 6.16f)
                arcToRelative(3.996f, 3.996f, 0f, true, true, -0.002f, 7.992f)
                arcToRelative(3.996f, 3.996f, 0f, false, true, 0.002f, -7.992f)
                close()
            }
        }.build()
        return _Nuget!!
    }

@Suppress("ObjectPropertyName")
private var _Nuget: ImageVector? = null
