package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.NetworkWifi2Bar: ImageVector
    get() {
        if (_NetworkWifi2Bar != null) {
            return _NetworkWifi2Bar!!
        }
        _NetworkWifi2Bar = ImageVector.Builder(
            name = "NetworkWifi2Bar",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(16.78f, 13.38f)
                arcTo(8.853f, 8.853f, 0f, false, false, 12f, 12f)
                curveToRelative(-1.76f, 0f, -3.4f, 0.5f, -4.78f, 1.38f)
                lineToRelative(-4.3f, -4.3f)
                curveTo(5.51f, 7.08f, 8.67f, 6f, 12f, 6f)
                reflectiveCurveToRelative(6.49f, 1.08f, 9.08f, 3.07f)
                lineToRelative(-4.3f, 4.31f)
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
                moveToRelative(4.78f, 9.38f)
                arcTo(8.853f, 8.853f, 0f, false, false, 12f, 12f)
                curveToRelative(-1.76f, 0f, -3.4f, 0.5f, -4.78f, 1.38f)
                lineToRelative(-4.3f, -4.3f)
                curveTo(5.51f, 7.08f, 8.67f, 6f, 12f, 6f)
                reflectiveCurveToRelative(6.49f, 1.08f, 9.08f, 3.07f)
                lineToRelative(-4.3f, 4.31f)
                close()
            }
        }.build()
        return _NetworkWifi2Bar!!
    }

@Suppress("ObjectPropertyName")
private var _NetworkWifi2Bar: ImageVector? = null
