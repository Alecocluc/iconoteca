package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Keploy: ImageVector
    get() {
        if (_Keploy != null) {
            return _Keploy!!
        }
        _Keploy = ImageVector.Builder(
            name = "Keploy",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.438f, 0f)
                curveTo(6.8952f, -0.0029f, 6.3924f, 0.2006f, 5.954f, 0.6725f)
                curveToRelative(-0.6953f, 0.7482f, -0.354f, 1.7371f, 0.5356f, 2.7936f)
                curveToRelative(2.751f, 0.6529f, 6.3299f, 2.3982f, 9.4374f, 4.8783f)
                curveTo(14.4729f, 6.0506f, 10.37f, 0.0158f, 7.4381f, 0f)
                close()
                moveTo(4.2622f, 3.5776f)
                curveToRelative(-1.304f, 0.0225f, -2.2213f, 0.4728f, -2.4983f, 1.4363f)
                curveTo(0.7452f, 8.5564f, 13.576f, 10.6173f, 13.576f, 10.6173f)
                curveToRelative(0.269f, 0.0468f, 0.4741f, 0.2807f, 0.4741f, 0.5625f)
                curveToRelative(0f, 0.292f, -0.22f, 0.5298f, -0.5034f, 0.564f)
                curveToRelative(-7.508f, -0.303f, -8.8518f, 4.309f, -8.8518f, 4.309f)
                curveTo(3.2689f, 20.6625f, 7.6858f, 24f, 7.6858f, 24f)
                curveToRelative(-2.1293f, -8.5433f, 7.0439f, -4.9774f, 7.0439f, -4.9774f)
                curveToRelative(7.5638f, 2.5793f, 7.8292f, 0.526f, 7.4649f, -1.0566f)
                curveToRelative(-0.0027f, -0.0127f, -0.0037f, -0.0256f, -0.0067f, -0.0386f)
                curveTo(20.4495f, 9.987f, 9.3782f, 3.4895f, 4.262f, 3.5776f)
                close()
                moveToRelative(14.3353f, 10.5971f)
                curveToRelative(0.2358f, -0.0018f, 0.524f, 0.1173f, 0.7714f, 0.3406f)
                curveToRelative(0.396f, 0.3576f, 0.5366f, 0.8461f, 0.3148f, 1.091f)
                curveToRelative(-0.222f, 0.2447f, -0.723f, 0.1535f, -1.1193f, -0.2035f)
                curveToRelative(-0.3954f, -0.3573f, -0.536f, -0.8458f, -0.3141f, -1.0906f)
                curveToRelative(0.0832f, -0.0918f, 0.2058f, -0.1364f, 0.3472f, -0.1375f)
                close()
            }
        }.build()
        return _Keploy!!
    }

@Suppress("ObjectPropertyName")
private var _Keploy: ImageVector? = null
