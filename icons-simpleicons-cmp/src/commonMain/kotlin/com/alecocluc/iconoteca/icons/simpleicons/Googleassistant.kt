package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Googleassistant: ImageVector
    get() {
        if (_Googleassistant != null) {
            return _Googleassistant!!
        }
        _Googleassistant = ImageVector.Builder(
            name = "Googleassistant",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.365f, 8.729f)
                curveToRelative(0.9f, 0f, 1.635f, -0.735f, 1.635f, -1.635f)
                reflectiveCurveToRelative(-0.735f, -1.636f, -1.635f, -1.636f)
                reflectiveCurveToRelative(-1.636f, 0.735f, -1.636f, 1.636f)
                reflectiveCurveToRelative(0.723f, 1.635f, 1.636f, 1.635f)
                moveToRelative(-4.907f, 5.452f)
                arcToRelative(3.27f, 3.27f, 0f, true, false, 0f, -6.542f)
                arcToRelative(3.27f, 3.27f, 0f, false, false, 0f, 6.542f)
                moveToRelative(0f, 8.722f)
                curveToRelative(2.105f, 0f, 3.816f, -1.711f, 3.816f, -3.829f)
                reflectiveCurveToRelative(-1.711f, -3.816f, -3.829f, -3.816f)
                arcToRelative(3.82f, 3.82f, 0f, false, false, -3.816f, 3.816f)
                arcToRelative(3.825f, 3.825f, 0f, false, false, 3.829f, 3.83f)
                moveTo(6.542f, 14.18f)
                arcToRelative(6.542f, 6.542f, 0f, true, false, 0f, -13.084f)
                arcToRelative(6.542f, 6.542f, 0f, true, false, 0f, 13.084f)
            }
        }.build()
        return _Googleassistant!!
    }

@Suppress("ObjectPropertyName")
private var _Googleassistant: ImageVector? = null
