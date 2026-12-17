package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Traccar: ImageVector
    get() {
        if (_Traccar != null) {
            return _Traccar!!
        }
        _Traccar = ImageVector.Builder(
            name = "Traccar",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.0011f, 1.6096f)
                curveTo(0.2624f, 4.9226f, -1.7038f, 12.2603f, 1.6096f, 17.9989f)
                curveToRelative(3.313f, 5.7387f, 10.6507f, 7.7049f, 16.3893f, 4.3916f)
                curveToRelative(5.7387f, -3.313f, 7.7049f, -10.6507f, 4.3916f, -16.3894f)
                curveTo(19.0775f, 0.2624f, 11.7398f, -1.704f, 6.0011f, 1.6096f)
                moveToRelative(0.7057f, 1.2224f)
                curveToRelative(5.0637f, -2.9233f, 11.538f, -1.1884f, 14.4616f, 3.8748f)
                curveToRelative(2.9232f, 5.0636f, 1.1884f, 11.5379f, -3.8748f, 14.4616f)
                curveToRelative(-5.0636f, 2.9232f, -11.538f, 1.1884f, -14.4616f, -3.8748f)
                curveTo(-0.0912f, 12.2299f, 1.6436f, 5.7556f, 6.7068f, 2.832f)
                moveToRelative(3.9141f, 14.3151f)
                arcToRelative(3.7678f, 3.7678f, 0f, true, true, -3.768f, -6.5262f)
                lineToRelative(1.884f, 3.2631f)
                close()
                moveToRelative(5.7255f, -11.3953f)
                lineToRelative(-1.1763f, 1.495f)
                curveToRelative(0.6649f, 0.5112f, 1.2792f, 1.1559f, 1.7246f, 1.9274f)
                reflectiveCurveToRelative(0.6967f, 1.6258f, 0.8069f, 2.4573f)
                lineToRelative(1.8828f, -0.2712f)
                curveToRelative(-0.1405f, -1.074f, -0.4828f, -2.1316f, -1.0581f, -3.128f)
                curveToRelative(-0.5753f, -0.9965f, -1.3201f, -1.8218f, -2.1799f, -2.4805f)
                moveTo(14.074f, 8.7632f)
                lineToRelative(-1.1763f, 1.4949f)
                curveToRelative(0.2745f, 0.216f, 0.5484f, 0.479f, 0.7338f, 0.8f)
                curveToRelative(0.1853f, 0.321f, 0.2761f, 0.6897f, 0.3259f, 1.0355f)
                lineToRelative(1.8828f, -0.2713f)
                curveToRelative(-0.0802f, -0.5881f, -0.2619f, -1.1608f, -0.5769f, -1.7064f)
                curveToRelative(-0.3154f, -0.5455f, -0.7201f, -0.9896f, -1.1892f, -1.353f)
                close()
                moveToRelative(-3.8317f, 3.708f)
                arcToRelative(0.942f, 0.942f, 0f, true, false, 1.884f, 0f)
                arcToRelative(0.942f, 0.942f, 0f, true, false, -1.884f, 0f)
            }
        }.build()
        return _Traccar!!
    }

@Suppress("ObjectPropertyName")
private var _Traccar: ImageVector? = null
