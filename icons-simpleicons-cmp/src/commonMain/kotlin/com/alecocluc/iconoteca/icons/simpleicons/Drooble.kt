package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Drooble: ImageVector
    get() {
        if (_Drooble != null) {
            return _Drooble!!
        }
        _Drooble = ImageVector.Builder(
            name = "Drooble",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 11.986f)
                arcToRelative(7.599f, 7.599f, 0f, false, false, -7f, -7.559f)
                verticalLineToRelative(7.574f)
                arcToRelative(5f, 5f, 0f, false, true, -10f, 0f)
                curveToRelative(0f, -3.604f, 3.707f, -6.022f, 7f, -4.583f)
                verticalLineTo(0.17f)
                curveTo(6.615f, -1.069f, 0f, 4.63f, 0f, 12f)
                curveToRelative(0f, 6.628f, 5.373f, 12f, 12f, 12f)
                curveToRelative(6.628f, 0f, 12f, -5.372f, 12f, -12f)
                verticalLineToRelative(-0.014f)
                moveToRelative(-14f, 0.015f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -4f, 0f)
                moveToRelative(14f, -0.015f)
                arcToRelative(7.599f, 7.599f, 0f, false, false, -7f, -7.559f)
                verticalLineToRelative(7.574f)
                arcToRelative(5f, 5f, 0f, false, true, -10f, 0f)
                curveToRelative(0f, -3.604f, 3.707f, -6.022f, 7f, -4.583f)
                verticalLineTo(0.17f)
                curveTo(6.615f, -1.069f, 0f, 4.63f, 0f, 12f)
                curveToRelative(0f, 6.628f, 5.373f, 12f, 12f, 12f)
                curveToRelative(6.628f, 0f, 12f, -5.372f, 12f, -12f)
                verticalLineToRelative(-0.014f)
                moveToRelative(-14f, 0.015f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -4f, 0f)
                close()
            }
        }.build()
        return _Drooble!!
    }

@Suppress("ObjectPropertyName")
private var _Drooble: ImageVector? = null
