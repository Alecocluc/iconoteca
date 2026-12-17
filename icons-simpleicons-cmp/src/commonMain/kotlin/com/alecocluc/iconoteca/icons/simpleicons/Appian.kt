package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Appian: ImageVector
    get() {
        if (_Appian != null) {
            return _Appian!!
        }
        _Appian = ImageVector.Builder(
            name = "Appian",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.646f, 6.117f)
                curveTo(19.538f, 1.763f, 17.883f, 0f, 13.636f, 0f)
                horizontalLineTo(7.34f)
                verticalLineToRelative(4.066f)
                horizontalLineToRelative(4.57f)
                curveToRelative(1.799f, 0f, 2.807f, 0f, 2.807f, 1.655f)
                verticalLineToRelative(2.375f)
                curveToRelative(-0.828f, 0f, -2.88f, -0.036f, -4.426f, -0.036f)
                curveToRelative(-4.246f, 0f, -5.83f, 1.727f, -5.937f, 6.117f)
                verticalLineToRelative(3.742f)
                curveToRelative(0.108f, 4.102f, 1.51f, 5.865f, 5.253f, 6.081f)
                lineToRelative(3.85f, -4.066f)
                curveToRelative(-0.397f, 0.036f, -0.864f, 0.036f, -1.44f, 0.036f)
                curveToRelative(-1.798f, 0f, -2.806f, 0f, -2.806f, -1.655f)
                verticalLineToRelative(-4.57f)
                curveToRelative(0f, -1.655f, 1.007f, -1.655f, 2.806f, -1.655f)
                curveToRelative(1.908f, 0f, 2.807f, 0f, 2.807f, 1.655f)
                verticalLineToRelative(10.22f)
                horizontalLineToRelative(4.821f)
                close()
            }
        }.build()
        return _Appian!!
    }

@Suppress("ObjectPropertyName")
private var _Appian: ImageVector? = null
