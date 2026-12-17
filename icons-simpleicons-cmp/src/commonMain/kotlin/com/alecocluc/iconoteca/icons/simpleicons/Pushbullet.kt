package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Pushbullet: ImageVector
    get() {
        if (_Pushbullet != null) {
            return _Pushbullet!!
        }
        _Pushbullet = ImageVector.Builder(
            name = "Pushbullet",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                arcTo(12f, 12f, 0f, false, false, 0f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 12f, 0f)
                close()
                moveToRelative(0f, 1.688f)
                arcTo(10.312f, 10.312f, 0f, false, true, 22.312f, 12f)
                arcTo(10.312f, 10.312f, 0f, false, true, 12f, 22.312f)
                arcTo(10.312f, 10.312f, 0f, false, true, 1.688f, 12f)
                arcTo(10.312f, 10.312f, 0f, false, true, 12f, 1.688f)
                close()
                moveTo(7.258f, 6.92f)
                arcToRelative(0.659f, 0.772f, 0f, false, false, -0.659f, 0.772f)
                verticalLineToRelative(8.643f)
                arcToRelative(0.603f, 0.603f, 0f, false, false, 0.603f, 0.603f)
                horizontalLineToRelative(1.733f)
                arcToRelative(0.603f, 0.603f, 0f, false, false, 0.603f, -0.603f)
                verticalLineTo(7.692f)
                arcToRelative(0.659f, 0.772f, 0f, false, false, -0.658f, -0.772f)
                close()
                moveToRelative(6.94f, 0.001f)
                curveToRelative(-0.975f, 0.005f, -1.93f, 0.005f, -2.867f, 0.002f)
                curveToRelative(-0.28f, 0f, -0.474f, 0.254f, -0.534f, 0.499f)
                arcToRelative(1.7f, 1.7f, 0f, false, false, -0.043f, 0.405f)
                curveToRelative(0.004f, 2.854f, 0.007f, 5.677f, 0.007f, 8.47f)
                curveToRelative(0f, 0.397f, 0.21f, 0.643f, 0.589f, 0.641f)
                curveToRelative(1.002f, -0.004f, 1.967f, -0.003f, 2.895f, 0f)
                curveToRelative(0.058f, 0f, 0.129f, 0.022f, 0.176f, 0.02f)
                curveToRelative(0.824f, -0.018f, 1.552f, -0.251f, 2.182f, -0.698f)
                curveToRelative(2.02f, -1.43f, 2.554f, -4.264f, 1.662f, -6.47f)
                curveToRelative(-0.574f, -1.417f, -1.743f, -2.573f, -3.27f, -2.82f)
                arcToRelative(5.027f, 5.027f, 0f, false, false, -0.797f, -0.049f)
                close()
            }
        }.build()
        return _Pushbullet!!
    }

@Suppress("ObjectPropertyName")
private var _Pushbullet: ImageVector? = null
