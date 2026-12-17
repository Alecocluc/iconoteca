package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Await: ImageVector
    get() {
        if (_Await != null) {
            return _Await!!
        }
        _Await = ImageVector.Builder(
            name = "Await",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveToRelative(5.523f, 0f, 10f, 4.477f, 10f, 10f)
                verticalLineToRelative(9f)
                arcToRelative(3.125f, 3.125f, 0f, false, true, -4.694f, 2.703f)
                arcTo(3.126f, 3.126f, 0f, false, true, 12f, 23f)
                arcToRelative(3.126f, 3.126f, 0f, false, true, -5.306f, -1.297f)
                arcTo(3.125f, 3.125f, 0f, false, true, 2f, 19f)
                verticalLineToRelative(-9f)
                curveTo(2f, 4.477f, 6.477f, 0f, 12f, 0f)
                moveToRelative(-1.25f, 10.625f)
                arcToRelative(0.625f, 0.625f, 0f, false, false, -0.625f, 0.625f)
                arcToRelative(1.875f, 1.875f, 0f, false, false, 3.75f, 0f)
                arcToRelative(0.625f, 0.625f, 0f, false, false, -0.625f, -0.625f)
                close()
                moveToRelative(-1.875f, -5f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(1.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.5f, 0f)
                verticalLineToRelative(-1.25f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                moveToRelative(6.25f, 0f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(1.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.5f, 0f)
                verticalLineToRelative(-1.25f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
            }
        }.build()
        return _Await!!
    }

@Suppress("ObjectPropertyName")
private var _Await: ImageVector? = null
