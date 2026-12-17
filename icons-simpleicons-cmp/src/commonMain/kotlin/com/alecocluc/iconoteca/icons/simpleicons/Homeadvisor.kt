package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Homeadvisor: ImageVector
    get() {
        if (_Homeadvisor != null) {
            return _Homeadvisor!!
        }
        _Homeadvisor = ImageVector.Builder(
            name = "Homeadvisor",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.98f, 2.442f)
                horizontalLineTo(8.02f)
                lineTo(0f, 10.46f)
                horizontalLineToRelative(2.275f)
                lineToRelative(6.882f, -6.88f)
                lineToRelative(6.881f, 6.881f)
                horizontalLineTo(24f)
                lineToRelative(-8.02f, -8.018f)
                moveToRelative(-0.492f, 9.348f)
                lineTo(9.157f, 5.459f)
                lineTo(4.01f, 10.605f)
                verticalLineToRelative(4.987f)
                arcToRelative(1.33f, 1.33f, 0f, false, false, 1.329f, 1.329f)
                horizontalLineToRelative(6.077f)
                lineToRelative(4.637f, 4.637f)
                verticalLineToRelative(-4.637f)
                horizontalLineToRelative(2.598f)
                arcToRelative(1.33f, 1.33f, 0f, false, false, 1.33f, -1.33f)
                verticalLineTo(11.79f)
                horizontalLineToRelative(-4.494f)
                close()
            }
        }.build()
        return _Homeadvisor!!
    }

@Suppress("ObjectPropertyName")
private var _Homeadvisor: ImageVector? = null
