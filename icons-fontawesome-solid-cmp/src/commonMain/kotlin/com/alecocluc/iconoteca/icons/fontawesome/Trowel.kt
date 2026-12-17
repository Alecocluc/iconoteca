package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Trowel: ImageVector
    get() {
        if (_Trowel != null) {
            return _Trowel!!
        }
        _Trowel = ImageVector.Builder(
            name = "Trowel",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(407.9f, 181.4f)
                lineTo(277.3f, 312f)
                lineTo(342.6f, 377.4f)
                curveToRelative(7.9f, 7.9f, 11.1f, 19.4f, 8.4f, 30.3f)
                reflectiveCurveToRelative(-10.8f, 19.6f, -21.5f, 22.9f)
                lineToRelative(-256f, 80f)
                curveToRelative(-11.4f, 3.5f, -23.8f, 0.5f, -32.2f, -7.9f)
                reflectiveCurveToRelative(-11.5f, -20.8f, -7.9f, -32.2f)
                lineToRelative(80f, -256f)
                curveToRelative(3.3f, -10.7f, 12f, -18.9f, 22.9f, -21.5f)
                reflectiveCurveToRelative(22.4f, 0.5f, 30.3f, 8.4f)
                lineTo(232f, 266.7f)
                lineTo(362.6f, 136.1f)
                curveToRelative(-14.3f, -14.6f, -14.2f, -38f, 0.3f, -52.5f)
                lineToRelative(95.4f, -95.4f)
                curveToRelative(26.9f, -26.9f, 70.5f, -26.9f, 97.5f, 0f)
                reflectiveCurveToRelative(26.9f, 70.5f, 0f, 97.5f)
                lineToRelative(-95.4f, 95.4f)
                curveToRelative(-14.5f, 14.5f, -37.9f, 14.6f, -52.5f, 0.3f)
                close()
            }
        }.build()
        return _Trowel!!
    }

@Suppress("ObjectPropertyName")
private var _Trowel: ImageVector? = null
