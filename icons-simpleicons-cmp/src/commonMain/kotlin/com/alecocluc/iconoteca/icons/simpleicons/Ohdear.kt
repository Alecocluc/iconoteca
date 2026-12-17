package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Ohdear: ImageVector
    get() {
        if (_Ohdear != null) {
            return _Ohdear!!
        }
        _Ohdear = ImageVector.Builder(
            name = "Ohdear",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(10.811f, 9.3333f)
                curveToRelative(2.5345f, 0f, 4.5966f, 1.9939f, 4.5966f, 4.4444f)
                curveToRelative(0f, 2.4506f, -2.0621f, 4.4444f, -4.5966f, 4.4444f)
                curveToRelative(-2.2139f, 0f, -4.0673f, -1.5215f, -4.5007f, -3.5397f)
                horizontalLineToRelative(-6.3101f)
                verticalLineToRelative(-1.7972f)
                horizontalLineToRelative(6.3072f)
                curveToRelative(0.42873f, -2.0242f, 2.285f, -3.5519f, 4.5036f, -3.5519f)
                close()
                moveToRelative(7.3308f, -3.5556f)
                verticalLineToRelative(3.8766f)
                curveToRelative(0.60102f, -0.38439f, 1.3334f, -0.586f, 2.1395f, -0.586f)
                curveToRelative(1.7157f, 0f, 3.7189f, 1.1521f, 3.7189f, 4.3993f)
                verticalLineToRelative(4.4583f)
                horizontalLineToRelative(-1.8453f)
                verticalLineToRelative(-4.4583f)
                curveToRelative(0f, -1.0234f, -0.25022f, -1.7562f, -0.74385f, -2.1787f)
                curveToRelative(-0.38875f, -0.33283f, -0.84479f, -0.40252f, -1.1591f, -0.40252f)
                curveToRelative(-0.96256f, 0f, -2.1102f, 0.44768f, -2.1102f, 2.5812f)
                verticalLineToRelative(4.4583f)
                horizontalLineToRelative(-1.8453f)
                verticalLineToRelative(-12.148f)
                close()
                moveToRelative(-7.3308f, 5.3741f)
                curveToRelative(-1.4978f, 0f, -2.7159f, 1.178f, -2.7159f, 2.6259f)
                reflectiveCurveToRelative(1.218f, 2.6259f, 2.7159f, 2.6259f)
                curveToRelative(1.4975f, 0f, 2.7155f, -1.178f, 2.7155f, -2.6259f)
                reflectiveCurveToRelative(-1.218f, -2.6259f, -2.7155f, -2.6259f)
                close()
            }
        }.build()
        return _Ohdear!!
    }

@Suppress("ObjectPropertyName")
private var _Ohdear: ImageVector? = null
