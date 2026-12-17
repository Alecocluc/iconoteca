package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Sahibinden: ImageVector
    get() {
        if (_Sahibinden != null) {
            return _Sahibinden!!
        }
        _Sahibinden = ImageVector.Builder(
            name = "Sahibinden",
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
                close()
                moveToRelative(11.517f, 4.723f)
                curveToRelative(0.563f, -0.007f, 1.13f, -0.004f, 1.69f, 0.063f)
                curveToRelative(2.412f, 0.054f, 4.853f, 2.18f, 4.879f, 4.508f)
                horizontalLineToRelative(-3.319f)
                curveToRelative(0.009f, -0.694f, -0.603f, -1.555f, -1.279f, -1.732f)
                curveToRelative(-1.105f, -0.269f, -2.46f, -0.355f, -3.43f, 0.294f)
                curveToRelative(-0.738f, 0.445f, -1.065f, 1.672f, -0.095f, 2.056f)
                curveToRelative(2.288f, 1.083f, 5.158f, 0.846f, 7.224f, 2.372f)
                curveToRelative(1.698f, 1.21f, 1.598f, 3.666f, 0.274f, 5.086f)
                curveToRelative(-1.718f, 1.84f, -4.636f, 2.132f, -7.099f, 1.782f)
                curveToRelative(-2.448f, -0.117f, -4.755f, -2.245f, -4.819f, -4.562f)
                horizontalLineToRelative(3.311f)
                curveToRelative(-0.056f, 0.832f, 0.638f, 1.557f, 1.46f, 1.822f)
                curveToRelative(1.27f, 0.275f, 2.726f, 0.358f, 3.93f, -0.19f)
                curveToRelative(0.96f, -0.323f, 1.024f, -1.544f, 0.284f, -2.103f)
                curveToRelative(-1.595f, -0.897f, -3.565f, -0.924f, -5.297f, -1.518f)
                curveToRelative(-2.012f, -0.39f, -3.643f, -2.278f, -3.26f, -4.197f)
                curveToRelative(0.424f, -2.342f, 3.127f, -3.727f, 5.546f, -3.681f)
                close()
            }
        }.build()
        return _Sahibinden!!
    }

@Suppress("ObjectPropertyName")
private var _Sahibinden: ImageVector? = null
