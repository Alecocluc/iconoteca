package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Steamdeck: ImageVector
    get() {
        if (_Steamdeck != null) {
            return _Steamdeck!!
        }
        _Steamdeck = ImageVector.Builder(
            name = "Steamdeck",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.999f, 0f)
                verticalLineToRelative(4.309f)
                curveToRelative(4.242f, 0f, 7.694f, 3.45f, 7.694f, 7.691f)
                reflectiveCurveToRelative(-3.452f, 7.691f, -7.694f, 7.691f)
                verticalLineTo(24f)
                curveToRelative(6.617f, 0f, 12f, -5.383f, 12f, -12f)
                reflectiveCurveToRelative(-5.383f, -12f, -12f, -12f)
                close()
                moveToRelative(0f, 6.011f)
                curveToRelative(-3.313f, 0f, -6f, 2.687f, -5.998f, 6f)
                arcToRelative(5.999f, 5.999f, 0f, true, false, 5.998f, -6f)
                close()
            }
        }.build()
        return _Steamdeck!!
    }

@Suppress("ObjectPropertyName")
private var _Steamdeck: ImageVector? = null
