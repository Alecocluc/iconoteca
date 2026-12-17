package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.SquarePiedPiper: ImageVector
    get() {
        if (_SquarePiedPiper != null) {
            return _SquarePiedPiper!!
        }
        _SquarePiedPiper = ImageVector.Builder(
            name = "SquarePiedPiper",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32.1f, 419f)
                lineToRelative(-32f, 60.2f)
                lineToRelative(0.8f, -328f)
                curveTo(0.9f, 85.3f, 54.1f, 32f, 120.1f, 32f)
                lineToRelative(327.2f, 0f)
                curveTo(354.3f, 60.9f, 257.4f, 126.2f, 193.4f, 200.6f)
                curveTo(122.8f, 282f, 82.7f, 338f, 32.1f, 419f)
                close()
                moveToRelative(416f, -387f)
                reflectiveCurveTo(305.3f, 98.8f, 261.7f, 199.1f)
                curveToRelative(-23.2f, 53.6f, -28.9f, 118.1f, -71f, 158.6f)
                curveToRelative(-28.9f, 27.8f, -69.8f, 38.2f, -105.3f, 56.3f)
                curveToRelative(-23.2f, 12f, -66.4f, 40.5f, -84.9f, 66f)
                lineToRelative(328.4f, 0f)
                curveToRelative(66f, 0f, 119.3f, -53.3f, 119.3f, -119.2f)
                curveToRelative(-0.1f, 0f, -0.1f, -328.8f, -0.1f, -328.8f)
                close()
            }
        }.build()
        return _SquarePiedPiper!!
    }

@Suppress("ObjectPropertyName")
private var _SquarePiedPiper: ImageVector? = null
