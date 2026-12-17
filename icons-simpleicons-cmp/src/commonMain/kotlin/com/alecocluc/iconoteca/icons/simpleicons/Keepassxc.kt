package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Keepassxc: ImageVector
    get() {
        if (_Keepassxc != null) {
            return _Keepassxc!!
        }
        _Keepassxc = ImageVector.Builder(
            name = "Keepassxc",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.378f, 0f, 0f, 5.378f, 0f, 12f)
                curveToRelative(0f, 6.623f, 5.378f, 12f, 12f, 12f)
                curveToRelative(6.623f, 0f, 12f, -5.377f, 12f, -12f)
                curveToRelative(0f, -6.622f, -5.377f, -12f, -12f, -12f)
                close()
                moveToRelative(0f, 0.791f)
                arcToRelative(11.203f, 11.203f, 0f, false, true, 11.209f, 11.21f)
                arcTo(11.202f, 11.202f, 0f, false, true, 12f, 23.208f)
                arcTo(11.203f, 11.203f, 0f, false, true, 0.791f, 12f)
                arcTo(11.203f, 11.203f, 0f, false, true, 12.001f, 0.791f)
                close()
                moveToRelative(0f, 1.871f)
                arcToRelative(9.356f, 9.356f, 0f, false, false, -1.705f, 0.162f)
                arcTo(1.746f, 1.746f, 0f, false, false, 12f, 4.95f)
                arcToRelative(1.746f, 1.746f, 0f, false, false, 1.706f, -2.126f)
                arcTo(9.342f, 9.342f, 0f, false, false, 12f, 2.662f)
                close()
                moveTo(7.2f, 4f)
                arcToRelative(9.338f, 9.338f, 0f, false, false, -4.54f, 8f)
                arcToRelative(9.338f, 9.338f, 0f, false, false, 18.677f, 0f)
                arcToRelative(9.338f, 9.338f, 0f, false, false, -4.54f, -7.998f)
                arcToRelative(4.888f, 4.888f, 0f, false, true, -2.701f, 5.365f)
                lineToRelative(-0.12f, 2.066f)
                lineToRelative(1.482f, 1.483f)
                lineToRelative(-1.483f, 1.482f)
                lineToRelative(0.989f, 0.989f)
                lineToRelative(-0.989f, 0.988f)
                lineToRelative(0.12f, 1.857f)
                lineTo(12f, 20.328f)
                lineToRelative(-2.096f, -2.096f)
                verticalLineTo(9.367f)
                arcTo(4.89f, 4.89f, 0f, false, true, 7.2f, 4f)
                close()
                moveToRelative(3.4f, 6.543f)
                verticalLineToRelative(6.99f)
                horizontalLineToRelative(0.7f)
                verticalLineToRelative(-6.99f)
                close()
            }
        }.build()
        return _Keepassxc!!
    }

@Suppress("ObjectPropertyName")
private var _Keepassxc: ImageVector? = null
