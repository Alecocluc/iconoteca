package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Natsdotio: ImageVector
    get() {
        if (_Natsdotio != null) {
            return _Natsdotio!!
        }
        _Natsdotio = ImageVector.Builder(
            name = "Natsdotio",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.004f, 0f)
                horizontalLineTo(0.404f)
                verticalLineToRelative(18.807f)
                horizontalLineToRelative(9.938f)
                lineToRelative(1.714f, 1.602f)
                verticalLineToRelative(-0.026f)
                lineTo(15.966f, 24f)
                verticalLineToRelative(-5.193f)
                horizontalLineToRelative(7.63f)
                verticalLineTo(0f)
                horizontalLineTo(12.003f)
                close()
                moveToRelative(7.578f, 14.45f)
                horizontalLineTo(15.38f)
                lineTo(6.898f, 6.519f)
                verticalLineToRelative(7.93f)
                horizontalLineTo(4.116f)
                verticalLineTo(4.376f)
                horizontalLineToRelative(4.349f)
                lineToRelative(8.344f, 7.784f)
                verticalLineTo(4.375f)
                horizontalLineToRelative(2.773f)
                verticalLineTo(14.45f)
                close()
            }
        }.build()
        return _Natsdotio!!
    }

@Suppress("ObjectPropertyName")
private var _Natsdotio: ImageVector? = null
