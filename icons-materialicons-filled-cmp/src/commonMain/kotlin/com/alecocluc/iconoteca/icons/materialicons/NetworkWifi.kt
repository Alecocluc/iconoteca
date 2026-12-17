package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.NetworkWifi: ImageVector
    get() {
        if (_NetworkWifi != null) {
            return _NetworkWifi!!
        }
        _NetworkWifi = ImageVector.Builder(
            name = "NetworkWifi",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 8.98f)
                arcTo(16.88f, 16.88f, 0f, false, false, 12f, 4f)
                curveTo(7.31f, 4f, 3.07f, 5.9f, 0f, 8.98f)
                lineTo(12f, 21f)
                lineTo(24f, 8.98f)
                close()
                moveToRelative(-21.08f, 0.09f)
                curveTo(5.51f, 7.08f, 8.67f, 6f, 12f, 6f)
                reflectiveCurveToRelative(6.49f, 1.08f, 9.08f, 3.07f)
                lineToRelative(-1.43f, 1.43f)
                curveTo(17.5f, 8.94f, 14.86f, 8f, 12f, 8f)
                reflectiveCurveToRelative(-5.5f, 0.94f, -7.65f, 2.51f)
                lineTo(2.92f, 9.07f)
                close()
            }
        }.build()
        return _NetworkWifi!!
    }

@Suppress("ObjectPropertyName")
private var _NetworkWifi: ImageVector? = null
