package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Commodore: ImageVector
    get() {
        if (_Commodore != null) {
            return _Commodore!!
        }
        _Commodore = ImageVector.Builder(
            name = "Commodore",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.202f, 0.798f)
                curveTo(5.016f, 0.798f, 0f, 5.814f, 0f, 12f)
                reflectiveCurveToRelative(5.016f, 11.202f, 11.202f, 11.202f)
                curveToRelative(1.094f, 0f, 2.153f, -0.157f, 3.154f, -0.45f)
                verticalLineToRelative(-5.335f)
                arcToRelative(6.27f, 6.27f, 0f, true, true, 0f, -10.839f)
                verticalLineToRelative(-5.33f)
                curveToRelative(-1f, -0.293f, -2.057f, -0.45f, -3.154f, -0.45f)
                close()
                moveToRelative(3.375f, 6.343f)
                verticalLineToRelative(4.304f)
                horizontalLineToRelative(5.27f)
                lineTo(24f, 7.14f)
                close()
                moveToRelative(-0.037f, 5.377f)
                verticalLineToRelative(4.304f)
                horizontalLineToRelative(9.423f)
                lineToRelative(-4.156f, -4.304f)
                close()
            }
        }.build()
        return _Commodore!!
    }

@Suppress("ObjectPropertyName")
private var _Commodore: ImageVector? = null
