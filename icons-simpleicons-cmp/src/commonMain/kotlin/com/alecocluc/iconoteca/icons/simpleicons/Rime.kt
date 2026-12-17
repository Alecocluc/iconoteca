package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Rime: ImageVector
    get() {
        if (_Rime != null) {
            return _Rime!!
        }
        _Rime = ImageVector.Builder(
            name = "Rime",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.733f, 0f)
                horizontalLineTo(2.267f)
                curveTo(1f, 0f, 0f, 1f, 0f, 2.267f)
                verticalLineToRelative(19.466f)
                curveTo(0f, 23f, 1f, 24f, 2.267f, 24f)
                horizontalLineToRelative(19.466f)
                curveTo(23f, 24f, 24f, 23f, 24f, 21.733f)
                verticalLineTo(2.267f)
                curveTo(24f, 1f, 22.933f, 0f, 21.733f, 0f)
                close()
                moveToRelative(-1.6f, 20.667f)
                horizontalLineTo(19.8f)
                curveToRelative(-0.6f, 0f, -5.933f, -0.134f, -7.733f, -0.134f)
                curveToRelative(-1.934f, 0f, -7.867f, 0.134f, -7.934f, 0.134f)
                horizontalLineTo(3.8f)
                verticalLineToRelative(-1.134f)
                lineTo(3.733f, 18.4f)
                horizontalLineToRelative(0.334f)
                curveToRelative(0.066f, 0f, 4.2f, -0.2f, 6.733f, -0.267f)
                verticalLineToRelative(-2.466f)
                curveToRelative(-2.733f, -0.134f, -4.667f, -0.867f, -5.933f, -2.134f)
                curveToRelative(-1.934f, -2f, -1.8f, -4.866f, -1.734f, -7.933f)
                verticalLineToRelative(-0.867f)
                lineToRelative(2.4f, 0.067f)
                verticalLineToRelative(0.933f)
                curveToRelative(-0.066f, 2.6f, -0.2f, 4.867f, 1.067f, 6.134f)
                curveToRelative(0.8f, 0.8f, 2.133f, 1.266f, 4.2f, 1.4f)
                verticalLineTo(3.533f)
                horizontalLineToRelative(2.4f)
                verticalLineTo(13.2f)
                curveToRelative(2f, -0.133f, 3.4f, -0.6f, 4.2f, -1.4f)
                curveToRelative(1.2f, -1.267f, 1.133f, -3.533f, 1.067f, -6.133f)
                verticalLineToRelative(-0.934f)
                lineToRelative(2.4f, -0.066f)
                verticalLineToRelative(0.866f)
                curveToRelative(0.133f, 3.067f, 0.2f, 5.934f, -1.734f, 7.934f)
                curveToRelative(-1.266f, 1.266f, -3.2f, 2f, -5.933f, 2.133f)
                verticalLineToRelative(2.467f)
                curveToRelative(2.467f, 0.066f, 6.667f, 0.266f, 6.733f, 0.266f)
                horizontalLineToRelative(0.334f)
                lineToRelative(-0.067f, 1.134f)
                close()
            }
        }.build()
        return _Rime!!
    }

@Suppress("ObjectPropertyName")
private var _Rime: ImageVector? = null
