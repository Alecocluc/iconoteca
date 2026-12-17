package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Farcaster: ImageVector
    get() {
        if (_Farcaster != null) {
            return _Farcaster!!
        }
        _Farcaster = ImageVector.Builder(
            name = "Farcaster",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.24f, 0.24f)
                horizontalLineTo(5.76f)
                curveTo(2.5789f, 0.24f, 0f, 2.8188f, 0f, 6f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 3.1811f, 2.5789f, 5.76f, 5.76f, 5.76f)
                horizontalLineToRelative(12.48f)
                curveToRelative(3.1812f, 0f, 5.76f, -2.5789f, 5.76f, -5.76f)
                verticalLineTo(6f)
                curveTo(24f, 2.8188f, 21.4212f, 0.24f, 18.24f, 0.24f)
                moveToRelative(0.8155f, 17.1662f)
                verticalLineToRelative(0.504f)
                curveToRelative(0.2868f, -0.0256f, 0.5458f, 0.1905f, 0.5439f, 0.479f)
                verticalLineToRelative(0.5688f)
                horizontalLineToRelative(-5.1437f)
                verticalLineToRelative(-0.5688f)
                curveToRelative(-0.0019f, -0.2885f, 0.2576f, -0.5047f, 0.5443f, -0.479f)
                verticalLineToRelative(-0.504f)
                curveToRelative(0f, -0.22f, 0.1525f, -0.402f, 0.358f, -0.458f)
                lineToRelative(-0.0095f, -4.3645f)
                curveToRelative(-0.1589f, -1.7366f, -1.6402f, -3.0979f, -3.4435f, -3.0979f)
                curveToRelative(-1.8038f, 0f, -3.2846f, 1.3613f, -3.4435f, 3.0979f)
                lineToRelative(-0.0096f, 4.3578f)
                curveToRelative(0.2276f, 0.0424f, 0.5318f, 0.2083f, 0.5395f, 0.4648f)
                verticalLineToRelative(0.504f)
                curveToRelative(0.2863f, -0.0256f, 0.5457f, 0.1905f, 0.5438f, 0.479f)
                verticalLineToRelative(0.5688f)
                horizontalLineTo(4.3915f)
                verticalLineToRelative(-0.5688f)
                curveToRelative(-0.0019f, -0.2885f, 0.2575f, -0.5047f, 0.5438f, -0.479f)
                verticalLineToRelative(-0.504f)
                curveToRelative(0f, -0.2529f, 0.2011f, -0.4548f, 0.4536f, -0.4724f)
                verticalLineToRelative(-7.895f)
                horizontalLineToRelative(-0.4905f)
                lineTo(4.2898f, 7.008f)
                lineToRelative(2.6405f, -0.0005f)
                verticalLineTo(5.0419f)
                horizontalLineToRelative(9.9495f)
                verticalLineToRelative(1.9656f)
                horizontalLineToRelative(2.8219f)
                lineToRelative(-0.6091f, 2.0314f)
                horizontalLineToRelative(-0.4901f)
                verticalLineToRelative(7.8949f)
                curveToRelative(0.2519f, 0.0177f, 0.453f, 0.2195f, 0.453f, 0.4724f)
            }
        }.build()
        return _Farcaster!!
    }

@Suppress("ObjectPropertyName")
private var _Farcaster: ImageVector? = null
