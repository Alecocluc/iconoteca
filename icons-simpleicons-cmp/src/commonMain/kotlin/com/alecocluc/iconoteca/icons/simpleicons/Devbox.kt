package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Devbox: ImageVector
    get() {
        if (_Devbox != null) {
            return _Devbox!!
        }
        _Devbox = ImageVector.Builder(
            name = "Devbox",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(19.546f, 7.5726f)
                lineToRelative(-1.531f, -1.5703f)
                curveToRelative(-0.4881f, 0.4371f, -0.965f, 0.8647f, -1.442f, 1.2922f)
                lineToRelative(-0.959f, 0.8596f)
                curveToRelative(1.3076f, 1.3446f, 2.5887f, 2.6624f, 3.8756f, 3.987f)
                lineToRelative(-2.4261f, 2.4956f)
                lineToRelative(-1.4508f, 1.4924f)
                curveToRelative(0.55f, 0.4988f, 1.0916f, 0.9897f, 1.6397f, 1.4864f)
                lineToRelative(0.765f, 0.6933f)
                lineToRelative(2.209f, -2.2773f)
                curveToRelative(1.2588f, -1.2976f, 2.5141f, -2.5916f, 3.7736f, -3.8905f)
                verticalLineToRelative(-0.001f)
                arcToRelative(20797.5906f, 20797.5906f, 0f, false, true, -4.454f, -4.5674f)
                close()
                moveTo(2.992f, 9.0716f)
                arcTo(16808.14f, 16808.14f, 0f, false, true, 0f, 12.141f)
                curveToRelative(2.0108f, 2.0727f, 3.9927f, 4.1152f, 5.9838f, 6.1666f)
                lineToRelative(0.5111f, -0.4635f)
                curveToRelative(0.638f, -0.5786f, 1.2616f, -1.144f, 1.8924f, -1.715f)
                lineToRelative(-1.447f, -1.4888f)
                curveToRelative(-0.8134f, -0.8368f, -1.6208f, -1.6676f, -2.431f, -2.5015f)
                curveToRelative(1.0462f, -1.075f, 2.0745f, -2.132f, 3.1094f, -3.1959f)
                lineToRelative(0.7674f, -0.7888f)
                curveToRelative(-0.4342f, -0.3892f, -0.861f, -0.7718f, -1.2883f, -1.1546f)
                lineToRelative(-1.114f, -0.9983f)
                verticalLineToRelative(0.0011f)
                curveToRelative(-0.9996f, 1.0251f, -1.9958f, 2.0472f, -2.992f, 3.0694f)
                close()
                moveToRelative(12.585f, -6.0372f)
                curveToRelative(-1.317f, 6.199f, -2.6283f, 12.3689f, -3.9453f, 18.5656f)
                lineToRelative(-0.1962f, -0.0387f)
                arcToRelative(2911.4317f, 2911.4317f, 0f, false, false, -3.0284f, -0.5957f)
                curveToRelative(0.8529f, -4.0118f, 1.7034f, -8.0133f, 2.5549f, -12.0196f)
                lineTo(12.3533f, 2.4f)
                close()
            }
        }.build()
        return _Devbox!!
    }

@Suppress("ObjectPropertyName")
private var _Devbox: ImageVector? = null
