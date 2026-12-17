package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Aegisauthenticator: ImageVector
    get() {
        if (_Aegisauthenticator != null) {
            return _Aegisauthenticator!!
        }
        _Aegisauthenticator = ImageVector.Builder(
            name = "Aegisauthenticator",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(6.9487f, 19.8732f)
                lineToRelative(-0.0074f, 0.0133f)
                arcToRelative(1.483f, 1.483f, 0f, false, false, -0.0013f, 1.469f)
                lineToRelative(0.3165f, 0.5565f)
                curveToRelative(0.2639f, 0.4638f, 0.7563f, 0.75f, 1.2897f, 0.75f)
                horizontalLineToRelative(0.0163f)
                curveToRelative(1.139f, 0f, 1.853f, -1.2301f, 1.2883f, -2.219f)
                lineToRelative(-0.325f, -0.5697f)
                curveToRelative(-0.5693f, -0.9974f, -2.0074f, -0.9974f, -2.577f, -0.0002f)
                moveToRelative(3.4905f, -6.1074f)
                arcToRelative(1.483f, 1.483f, 0f, false, false, -0.0013f, 1.4688f)
                lineToRelative(3.7964f, 6.6769f)
                curveToRelative(0.2639f, 0.4638f, 0.756f, 0.7503f, 1.2897f, 0.7503f)
                horizontalLineToRelative(0.0156f)
                curveToRelative(1.139f, 0f, 1.853f, -1.2301f, 1.2883f, -2.219f)
                lineToRelative(-3.8118f, -6.677f)
                curveToRelative(-0.5693f, -0.9974f, -2.0077f, -0.9974f, -2.5768f, 0f)
                moveToRelative(0.3275f, -11.692f)
                lineTo(0.1972f, 20.4648f)
                curveToRelative(-0.5618f, 0.9775f, 0.1438f, 2.1969f, 1.2713f, 2.1969f)
                arcToRelative(1.467f, 1.467f, 0f, false, false, 1.2734f, -0.7393f)
                lineToRelative(7.9513f, -13.9285f)
                curveToRelative(0.5632f, -0.9867f, 1.9861f, -0.9855f, 2.548f, 0.0026f)
                lineToRelative(7.9175f, 13.9239f)
                arcToRelative(1.466f, 1.466f, 0f, false, false, 1.2746f, 0.7416f)
                horizontalLineToRelative(0.0982f)
                curveToRelative(1.1255f, 0f, 1.8313f, -1.2152f, 1.2736f, -2.193f)
                lineTo(13.3116f, 2.0776f)
                curveToRelative(-0.5616f, -0.9844f, -1.98f, -0.9867f, -2.5448f, -0.0039f)
            }
        }.build()
        return _Aegisauthenticator!!
    }

@Suppress("ObjectPropertyName")
private var _Aegisauthenticator: ImageVector? = null
