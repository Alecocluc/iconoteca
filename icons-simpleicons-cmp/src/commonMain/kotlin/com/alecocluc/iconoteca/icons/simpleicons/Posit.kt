package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Posit: ImageVector
    get() {
        if (_Posit != null) {
            return _Posit!!
        }
        _Posit = ImageVector.Builder(
            name = "Posit",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0.953f)
                verticalLineToRelative(6.393f)
                lineToRelative(4.852f, 2.066f)
                lineToRelative(-3.27f, 1.447f)
                verticalLineToRelative(2.283f)
                lineToRelative(3.215f, 1.432f)
                lineTo(0f, 16.615f)
                verticalLineToRelative(6.432f)
                lineToRelative(11.918f, -5.256f)
                lineToRelative(0.082f, -0.035f)
                lineToRelative(0.082f, 0.035f)
                lineTo(24f, 23.047f)
                verticalLineToRelative(-6.432f)
                lineToRelative(-4.797f, -2.04f)
                lineToRelative(3.215f, -1.433f)
                verticalLineToRelative(-2.283f)
                lineToRelative(-3.27f, -1.447f)
                lineTo(24f, 7.346f)
                verticalLineTo(0.953f)
                lineTo(12f, 6.25f)
                close()
                moveToRelative(0.879f, 1.352f)
                lineToRelative(10.039f, 4.431f)
                lineToRelative(-4.96f, 2.19f)
                lineTo(0.879f, 6.763f)
                close()
                moveToRelative(22.242f, 0f)
                verticalLineToRelative(4.458f)
                lineToRelative(-5.066f, 2.162f)
                lineToRelative(-4.973f, -2.19f)
                lineToRelative(10.04f, -4.431f)
                close()
                moveTo(12f, 7.209f)
                lineToRelative(4.945f, 2.19f)
                lineToRelative(-4.95f, 2.107f)
                lineToRelative(-4.94f, -2.108f)
                close()
                moveTo(5.959f, 9.885f)
                lineToRelative(4.926f, 2.093f)
                lineToRelative(-0.006f, 0.002f)
                lineToRelative(0.006f, 0.002f)
                lineToRelative(-4.979f, 2.12f)
                lineToRelative(-3.446f, -1.529f)
                verticalLineToRelative(-1.148f)
                lineToRelative(3.5f, -1.541f)
                close()
                moveToRelative(12.082f, 0f)
                lineToRelative(3.514f, 1.54f)
                verticalLineToRelative(1.15f)
                lineToRelative(-3.448f, 1.526f)
                lineToRelative(-1.107f, 0.487f)
                lineToRelative(-4.994f, 2.21f)
                lineTo(7f, 14.589f)
                lineToRelative(4.994f, -2.133f)
                lineTo(17f, 14.588f)
                lineToRelative(1.094f, -0.487f)
                lineToRelative(-4.973f, -2.12f)
                close()
                moveTo(5.906f, 15.06f)
                lineToRelative(5.012f, 2.215f)
                lineToRelative(-0.066f, 0.03f)
                lineToRelative(-9.973f, 4.404f)
                verticalLineToRelative(-4.512f)
                close()
                moveToRelative(12.201f, 0f)
                lineToRelative(5.014f, 2.137f)
                verticalLineToRelative(4.512f)
                lineToRelative(-9.959f, -4.404f)
                lineToRelative(-0.066f, -0.03f)
                close()
            }
        }.build()
        return _Posit!!
    }

@Suppress("ObjectPropertyName")
private var _Posit: ImageVector? = null
