package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Smart: ImageVector
    get() {
        if (_Smart != null) {
            return _Smart!!
        }
        _Smart = ImageVector.Builder(
            name = "Smart",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.85f, 0.846f)
                arcTo(11.138f, 11.138f, 0f, false, false, 0f, 11.979f)
                verticalLineToRelative(0.04f)
                arcToRelative(11.136f, 11.136f, 0f, false, false, 10.844f, 11.135f)
                horizontalLineToRelative(0.283f)
                arcToRelative(10.983f, 10.983f, 0f, false, false, 4.041f, -0.758f)
                arcToRelative(0.395f, 0.395f, 0f, false, false, 0.256f, -0.369f)
                verticalLineToRelative(-5.564f)
                arcToRelative(0.21f, 0.21f, 0f, false, false, -0.274f, -0.195f)
                curveToRelative(-1.202f, 0.489f, -2.215f, 0.957f, -3.96f, 0.957f)
                arcToRelative(5.222f, 5.222f, 0f, false, true, -5.22f, -5.22f)
                arcToRelative(5.22f, 5.22f, 0f, false, true, 5.22f, -5.22f)
                curveToRelative(1.745f, 0f, 2.758f, 0.467f, 3.96f, 0.955f)
                arcToRelative(0.21f, 0.21f, 0f, false, false, 0.274f, -0.193f)
                verticalLineTo(1.979f)
                arcToRelative(0.395f, 0.395f, 0f, false, false, -0.256f, -0.37f)
                arcToRelative(10.983f, 10.983f, 0f, false, false, -4.037f, -0.763f)
                close()
                moveToRelative(5.863f, 1.82f)
                verticalLineToRelative(18.67f)
                arcToRelative(0.238f, 0.238f, 0f, false, false, 0.377f, 0.19f)
                curveToRelative(3.413f, -2.122f, 6.91f, -8.16f, 6.91f, -9.52f)
                curveToRelative(0f, -1.36f, -3.497f, -7.396f, -6.91f, -9.522f)
                arcToRelative(0.238f, 0.238f, 0f, false, false, -0.377f, 0.182f)
                close()
            }
        }.build()
        return _Smart!!
    }

@Suppress("ObjectPropertyName")
private var _Smart: ImageVector? = null
