package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Migadu: ImageVector
    get() {
        if (_Migadu != null) {
            return _Migadu!!
        }
        _Migadu = ImageVector.Builder(
            name = "Migadu",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.082f, 1.8984f)
                curveToRelative(-3.8526f, 0f, -6.9911f, 3.0832f, -7.08f, 6.9141f)
                curveToRelative(0.0017f, 7.003f, -0.0042f, 3.8683f, 0f, 5.9219f)
                curveToRelative(-0.0635f, 3.5183f, 2.4066f, 7.254f, 7.082f, 7.3672f)
                horizontalLineToRelative(0.0058f)
                lineToRelative(0.0176f, -4.3106f)
                curveToRelative(-0.0094f, -0.0072f, -0.0333f, 0.0062f, -0.0234f, -0.0176f)
                arcToRelative(3.2156f, 3.2156f, 0f, false, true, -0.1777f, -0.0078f)
                curveToRelative(-0.4723f, -0.0681f, -0.883f, -0.1891f, -1.2286f, -0.3633f)
                curveToRelative(-0.7129f, -0.4136f, -1.2188f, -1.2338f, -1.3496f, -2.0156f)
                curveToRelative(-0.075f, -2.2967f, 1.6707f, -3.1776f, 2.754f, -3.1347f)
                curveToRelative(1.789f, 0.0708f, 2.8546f, 1.4727f, 2.7538f, 3.2539f)
                verticalLineToRelative(6.5957f)
                horizontalLineToRelative(4.3282f)
                verticalLineToRelative(-7.082f)
                arcToRelative(2.816f, 2.816f, 0f, false, true, 0.1093f, -0.7716f)
                curveToRelative(0.2989f, -1.0394f, 1.2046f, -1.8632f, 2.4453f, -1.9824f)
                horizontalLineToRelative(0.3829f)
                curveToRelative(1.4318f, 0.118f, 2.5303f, 1.269f, 2.5703f, 2.7188f)
                verticalLineToRelative(7.1172f)
                horizontalLineTo(24f)
                curveToRelative(-0.0058f, -2.3606f, 0.0002f, -4.7215f, 0f, -7.082f)
                curveToRelative(0f, -3.8933f, -3.1478f, -7.0575f, -7.0352f, -7.0821f)
                curveToRelative(-0.8926f, -0.0027f, -1.8444f, 0.1522f, -2.8007f, 0.5566f)
                lineToRelative(-0.0176f, -0.0097f)
                curveToRelative(-0.2552f, -3.6775f, -3.3229f, -6.586f, -7.0645f, -6.586f)
                close()
                moveToRelative(-2.7617f, 8.3203f)
                arcToRelative(1.0235f, 1.0235f, 0f, false, true, 1.0235f, 1.0235f)
                arcToRelative(1.0235f, 1.0235f, 0f, false, true, -1.0235f, 1.0234f)
                arcToRelative(1.0235f, 1.0235f, 0f, false, true, -1.0234f, -1.0234f)
                arcToRelative(1.0235f, 1.0235f, 0f, false, true, 1.0234f, -1.0235f)
                close()
            }
        }.build()
        return _Migadu!!
    }

@Suppress("ObjectPropertyName")
private var _Migadu: ImageVector? = null
