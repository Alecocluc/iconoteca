package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Netcup: ImageVector
    get() {
        if (_Netcup != null) {
            return _Netcup!!
        }
        _Netcup = ImageVector.Builder(
            name = "Netcup",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 0f)
                arcTo(5.239f, 5.239f, 0f, false, false, 0f, 5.25f)
                verticalLineToRelative(13.5f)
                arcTo(5.239f, 5.239f, 0f, false, false, 5.25f, 24f)
                horizontalLineToRelative(13.5f)
                arcTo(5.239f, 5.239f, 0f, false, false, 24f, 18.75f)
                verticalLineTo(5.25f)
                arcTo(5.239f, 5.239f, 0f, false, false, 18.75f, 0f)
                horizontalLineTo(5.25f)
                close()
                moveToRelative(-0.045f, 5.102f)
                horizontalLineToRelative(9.482f)
                curveToRelative(1.745f, 0f, 2.631f, 0.907f, 2.631f, 2.753f)
                verticalLineToRelative(8.352f)
                horizontalLineToRelative(1.477f)
                verticalLineToRelative(2.691f)
                horizontalLineToRelative(-4.666f)
                verticalLineTo(8.58f)
                curveToRelative(0f, -0.514f, -0.298f, -0.785f, -0.889f, -0.785f)
                horizontalLineTo(9.873f)
                verticalLineToRelative(11.103f)
                horizontalLineTo(6.682f)
                verticalLineTo(7.795f)
                horizontalLineTo(5.205f)
                verticalLineTo(5.102f)
                close()
            }
        }.build()
        return _Netcup!!
    }

@Suppress("ObjectPropertyName")
private var _Netcup: ImageVector? = null
