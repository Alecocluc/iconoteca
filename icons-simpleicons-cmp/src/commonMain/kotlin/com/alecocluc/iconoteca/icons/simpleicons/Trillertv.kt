package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Trillertv: ImageVector
    get() {
        if (_Trillertv != null) {
            return _Trillertv!!
        }
        _Trillertv = ImageVector.Builder(
            name = "Trillertv",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9.496f, 0.07f)
                lineToRelative(-1.8f, 3.107f)
                lineToRelative(-0.868f, -0.498f)
                curveToRelative(-1.269f, -0.729f, -2.852f, 0.184f, -2.852f, 1.64f)
                verticalLineToRelative(6.28f)
                lineToRelative(3.9f, -6.734f)
                lineTo(9.933f, 0.319f)
                arcToRelative(0.14f, 0.14f, 0f, false, false, -0.053f, -0.19f)
                lineToRelative(-0.19f, -0.11f)
                arcToRelative(0.143f, 0.143f, 0f, false, false, -0.193f, 0.05f)
                close()
                moveToRelative(-0.713f, 3.734f)
                lineToRelative(-4.807f, 8.301f)
                verticalLineToRelative(7.163f)
                curveToRelative(0f, 0.674f, 0.338f, 1.23f, 0.826f, 1.562f)
                lineToRelative(-1.65f, 2.85f)
                arcToRelative(0.14f, 0.14f, 0f, false, false, 0.05f, 0.192f)
                lineToRelative(0.192f, 0.109f)
                arcToRelative(0.142f, 0.142f, 0f, false, false, 0.193f, -0.05f)
                lineToRelative(1.665f, -2.874f)
                lineTo(13.629f, 6.59f)
                close()
                moveToRelative(11.63f, 2.547f)
                lineToRelative(-1.8f, 3.108f)
                lineToRelative(-4.33f, -2.49f)
                lineToRelative(-8.217f, 14.186f)
                arcToRelative(1.91f, 1.91f, 0f, false, false, 0.764f, -0.248f)
                lineToRelative(8.598f, -4.948f)
                lineToRelative(5.42f, -9.356f)
                arcToRelative(0.141f, 0.141f, 0f, false, false, -0.05f, -0.193f)
                curveToRelative(-0.065f, -0.035f, -0.128f, -0.073f, -0.192f, -0.11f)
                curveToRelative(-0.027f, -0.02f, -0.14f, -0.041f, -0.193f, 0.051f)
                close()
                moveToRelative(-0.711f, 3.735f)
                lineToRelative(-2.967f, 5.123f)
                lineToRelative(3.08f, -1.774f)
                curveToRelative(1.268f, -0.731f, 1.268f, -2.556f, 0f, -3.285f)
                close()
            }
        }.build()
        return _Trillertv!!
    }

@Suppress("ObjectPropertyName")
private var _Trillertv: ImageVector? = null
