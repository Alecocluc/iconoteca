package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Ted: ImageVector
    get() {
        if (_Ted != null) {
            return _Ted!!
        }
        _Ted = ImageVector.Builder(
            name = "Ted",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 7.664f)
                verticalLineToRelative(2.223f)
                horizontalLineToRelative(2.43f)
                verticalLineToRelative(6.449f)
                horizontalLineTo(5.1f)
                verticalLineToRelative(-6.45f)
                horizontalLineToRelative(2.43f)
                verticalLineTo(7.665f)
                close()
                moveToRelative(7.945f, 0f)
                verticalLineToRelative(8.672f)
                horizontalLineToRelative(7.31f)
                verticalLineToRelative(-2.223f)
                horizontalLineToRelative(-4.638f)
                verticalLineToRelative(-1.08f)
                horizontalLineToRelative(4.637f)
                verticalLineToRelative(-2.066f)
                horizontalLineToRelative(-4.637f)
                verticalLineToRelative(-1.08f)
                horizontalLineToRelative(4.637f)
                verticalLineTo(7.664f)
                close()
                moveToRelative(7.759f, 0f)
                verticalLineToRelative(8.672f)
                horizontalLineToRelative(3.863f)
                curveToRelative(3.024f, 0f, 4.433f, -1.688f, 4.433f, -4.349f)
                curveToRelative(0f, -2.185f, -1.021f, -4.323f, -3.912f, -4.323f)
                close()
                moveToRelative(2.672f, 2.223f)
                horizontalLineToRelative(0.85f)
                curveToRelative(1.931f, 0f, 2.102f, 1.518f, 2.102f, 2.063f)
                curveToRelative(0f, 0.815f, -0.243f, 2.163f, -1.907f, 2.163f)
                horizontalLineToRelative(-1.045f)
                close()
            }
        }.build()
        return _Ted!!
    }

@Suppress("ObjectPropertyName")
private var _Ted: ImageVector? = null
