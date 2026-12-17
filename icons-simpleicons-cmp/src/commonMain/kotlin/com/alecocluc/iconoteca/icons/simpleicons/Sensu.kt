package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Sensu: ImageVector
    get() {
        if (_Sensu != null) {
            return _Sensu!!
        }
        _Sensu = ImageVector.Builder(
            name = "Sensu",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 12f)
                lineTo(12f, 0f)
                lineTo(0f, 12f)
                lineToRelative(12f, 12f)
                lineToRelative(12f, -12f)
                close()
                moveTo(12f, 3.197f)
                lineToRelative(4.418f, 4.418f)
                curveToRelative(-1.445f, -0.386f, -2.93f, -0.586f, -4.418f, -0.586f)
                reflectiveCurveToRelative(-2.974f, 0.199f, -4.418f, 0.588f)
                lineTo(12f, 3.196f)
                close()
                moveTo(8.069f, 16.87f)
                curveToRelative(1.19f, -0.658f, 2.534f, -1.008f, 3.931f, -1.008f)
                reflectiveCurveToRelative(2.741f, 0.35f, 3.931f, 1.008f)
                lineTo(12f, 20.804f)
                lineTo(8.069f, 16.87f)
                close()
                moveToRelative(9.509f, -1.647f)
                curveToRelative(-1.697f, -1.08f, -3.636f, -1.622f, -5.578f, -1.622f)
                reflectiveCurveToRelative(-3.881f, 0.542f, -5.578f, 1.622f)
                lineToRelative(-3.103f, -3.101f)
                curveTo(5.822f, 10.284f, 8.834f, 9.29f, 12f, 9.29f)
                reflectiveCurveToRelative(6.178f, 0.994f, 8.681f, 2.832f)
                lineToRelative(-3.103f, 3.101f)
                close()
            }
        }.build()
        return _Sensu!!
    }

@Suppress("ObjectPropertyName")
private var _Sensu: ImageVector? = null
