package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Instatus: ImageVector
    get() {
        if (_Instatus != null) {
            return _Instatus!!
        }
        _Instatus = ImageVector.Builder(
            name = "Instatus",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(16.994f, 21.028f)
                curveToRelative(3.5843f, -1.91f, 5.471f, -5.759f, 5.0561f, -9.5637f)
                curveToRelative(-1.3206f, 1.0851f, -2.6237f, 2.3203f, -3.8709f, 3.6906f)
                curveToRelative(-2.0656f, 2.2694f, -3.7476f, 4.6559f, -4.9953f, 6.9817f)
                curveToRelative(1.2946f, -0.09715f, 2.5907f, -0.45868f, 3.8101f, -1.1086f)
                close()
                moveToRelative(-13.394f, -2.5626f)
                curveToRelative(-1.3408f, 1.8191f, -2.3771f, 4.4991f, -1.3032f, 5.3066f)
                curveToRelative(1.5151f, 1.1394f, 8.404f, -2.0133f, 13.908f, -8.8051f)
                curveToRelative(5.504f, -6.7918f, 7.3265f, -13.796f, 4.879f, -14.873f)
                curveToRelative(-1.1283f, -0.49644f, -3.486f, 1.083f, -4.8394f, 2.3943f)
                lineToRelative(0.58412f, 0.31415f)
                curveToRelative(1.332f, -0.85276f, 3.5528f, -1.7338f, 1.4995f, 1.9758f)
                curveToRelative(-0.0097f, 0.01768f, -0.01962f, 0.03541f, -0.02949f, 0.05317f)
                curveToRelative(-2.9067f, -2.2075f, -6.9471f, -2.662f, -10.379f, -0.8328f)
                curveToRelative(-4.7026f, 2.506f, -6.4831f, 8.3499f, -3.9771f, 13.052f)
                curveToRelative(0.58979f, 1.1067f, 1.3644f, 2.0516f, 2.2655f, 2.8168f)
                curveToRelative(-3.5586f, 2.7493f, -2.6905f, 0.35965f, -2.1925f, -0.8162f)
                close()
            }
        }.build()
        return _Instatus!!
    }

@Suppress("ObjectPropertyName")
private var _Instatus: ImageVector? = null
