package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.NetworkWifi1Bar: ImageVector
    get() {
        if (_NetworkWifi1Bar != null) {
            return _NetworkWifi1Bar!!
        }
        _NetworkWifi1Bar = ImageVector.Builder(
            name = "NetworkWifi1Bar",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(15.32f, 14.84f)
                curveTo(14.34f, 14.3f, 13.2f, 14f, 12f, 14f)
                curveToRelative(-1.2f, 0f, -2.34f, 0.3f, -3.32f, 0.84f)
                lineTo(2.92f, 9.07f)
                curveTo(5.51f, 7.08f, 8.67f, 6f, 12f, 6f)
                reflectiveCurveToRelative(6.49f, 1.08f, 9.08f, 3.07f)
                lineToRelative(-5.76f, 5.77f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 4f)
                curveTo(7.31f, 4f, 3.07f, 5.9f, 0f, 8.98f)
                lineTo(12f, 21f)
                lineTo(24f, 8.98f)
                arcTo(16.88f, 16.88f, 0f, false, false, 12f, 4f)
                close()
                moveToRelative(3.32f, 10.84f)
                curveTo(14.34f, 14.3f, 13.2f, 14f, 12f, 14f)
                curveToRelative(-1.2f, 0f, -2.34f, 0.3f, -3.32f, 0.84f)
                lineTo(2.92f, 9.07f)
                curveTo(5.51f, 7.08f, 8.67f, 6f, 12f, 6f)
                reflectiveCurveToRelative(6.49f, 1.08f, 9.08f, 3.07f)
                lineToRelative(-5.76f, 5.77f)
                close()
            }
        }.build()
        return _NetworkWifi1Bar!!
    }

@Suppress("ObjectPropertyName")
private var _NetworkWifi1Bar: ImageVector? = null
