package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Hetzner: ImageVector
    get() {
        if (_Hetzner != null) {
            return _Hetzner!!
        }
        _Hetzner = ImageVector.Builder(
            name = "Hetzner",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(24f)
                verticalLineTo(0f)
                horizontalLineTo(0f)
                close()
                moveToRelative(4.602f, 4.025f)
                horizontalLineToRelative(2.244f)
                curveToRelative(0.509f, 0f, 0.716f, 0.215f, 0.716f, 0.717f)
                verticalLineToRelative(5.64f)
                horizontalLineToRelative(8.883f)
                verticalLineToRelative(-5.64f)
                curveToRelative(0f, -0.509f, 0.215f, -0.717f, 0.717f, -0.717f)
                horizontalLineToRelative(2.229f)
                curveToRelative(0.5f, 0f, 0.71f, 0.23f, 0.724f, 0.717f)
                verticalLineToRelative(14.516f)
                curveToRelative(0f, 0.509f, -0.215f, 0.717f, -0.717f, 0.717f)
                horizontalLineToRelative(-2.23f)
                curveToRelative(-0.51f, 0f, -0.717f, -0.215f, -0.717f, -0.717f)
                verticalLineToRelative(-5.735f)
                horizontalLineTo(7.562f)
                verticalLineToRelative(5.735f)
                curveToRelative(0f, 0.516f, -0.215f, 0.717f, -0.716f, 0.717f)
                horizontalLineTo(4.602f)
                curveToRelative(-0.51f, 0f, -0.717f, -0.208f, -0.717f, -0.717f)
                verticalLineTo(4.742f)
                curveToRelative(0f, -0.509f, 0.207f, -0.717f, 0.717f, -0.717f)
                close()
            }
        }.build()
        return _Hetzner!!
    }

@Suppress("ObjectPropertyName")
private var _Hetzner: ImageVector? = null
