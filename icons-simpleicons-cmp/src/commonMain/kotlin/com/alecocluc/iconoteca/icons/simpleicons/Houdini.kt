package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Houdini: ImageVector
    get() {
        if (_Houdini != null) {
            return _Houdini!!
        }
        _Houdini = ImageVector.Builder(
            name = "Houdini",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 19.635f)
                verticalLineTo(24f)
                horizontalLineToRelative(3.824f)
                arcTo(8.662f, 8.662f, 0f, false, true, 0f, 19.635f)
                close()
                moveToRelative(16.042f, -4.555f)
                curveToRelative(0f, -4.037f, -3.253f, -7.92f, -8.111f, -8.089f)
                curveTo(4.483f, 6.873f, 1.801f, 8.136f, 0f, 10.005f)
                verticalLineToRelative(4.209f)
                curveToRelative(1.224f, -3.549f, 4.595f, -5.158f, 7.419f, -5.128f)
                curveToRelative(3.531f, 0.041f, 6.251f, 2.703f, 6.275f, 5.72f)
                curveToRelative(0f, 2.878f, -1.183f, 4.992f, -4.436f, 5.516f)
                curveToRelative(-1.774f, 0.296f, -4.548f, -0.754f, -4.436f, -3.434f)
                curveToRelative(0.065f, -1.381f, 1.138f, -2.162f, 2.366f, -2.106f)
                curveToRelative(-1.207f, 1.618f, 0.39f, 2.801f, 1.52f, 2.561f)
                arcToRelative(2.51f, 2.51f, 0f, false, false, 1.966f, -2.502f)
                curveToRelative(0f, -1.017f, -0.958f, -2.662f, -3.333f, -2.6f)
                curveToRelative(-2.936f, 0.068f, -4.785f, 2.183f, -4.85f, 4.797f)
                curveToRelative(-0.071f, 3.28f, 3.007f, 5.457f, 6.174f, 5.483f)
                curveToRelative(4.633f, 0.059f, 7.395f, -2.984f, 7.377f, -7.441f)
                close()
                moveTo(0f, 0f)
                verticalLineToRelative(6.906f)
                arcToRelative(12.855f, 12.855f, 0f, false, true, 7.931f, -2.609f)
                curveToRelative(6.801f, 0f, 11.134f, 4.762f, 11.131f, 10.765f)
                curveToRelative(0f, 4.17f, -1.946f, 7.308f, -4.995f, 8.938f)
                horizontalLineTo(24f)
                verticalLineTo(0f)
                horizontalLineTo(0f)
                close()
            }
        }.build()
        return _Houdini!!
    }

@Suppress("ObjectPropertyName")
private var _Houdini: ImageVector? = null
