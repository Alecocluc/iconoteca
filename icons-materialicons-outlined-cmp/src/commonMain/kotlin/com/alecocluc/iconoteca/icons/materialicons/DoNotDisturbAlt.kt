package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.DoNotDisturbAlt: ImageVector
    get() {
        if (_DoNotDisturbAlt != null) {
            return _DoNotDisturbAlt!!
        }
        _DoNotDisturbAlt = ImageVector.Builder(
            name = "DoNotDisturbAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveTo(6.5f, 2f, 2f, 6.5f, 2f, 12f)
                reflectiveCurveToRelative(4.5f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.5f, 10f, -10f)
                reflectiveCurveTo(17.5f, 2f, 12f, 2f)
                close()
                moveTo(4f, 12f)
                curveToRelative(0f, -4.4f, 3.6f, -8f, 8f, -8f)
                curveToRelative(1.8f, 0f, 3.5f, 0.6f, 4.9f, 1.7f)
                lineTo(5.7f, 16.9f)
                curveTo(4.6f, 15.5f, 4f, 13.8f, 4f, 12f)
                close()
                moveToRelative(8f, 8f)
                curveToRelative(-1.8f, 0f, -3.5f, -0.6f, -4.9f, -1.7f)
                lineTo(18.3f, 7.1f)
                curveTo(19.4f, 8.5f, 20f, 10.2f, 20f, 12f)
                curveToRelative(0f, 4.4f, -3.6f, 8f, -8f, 8f)
                close()
            }
        }.build()
        return _DoNotDisturbAlt!!
    }

@Suppress("ObjectPropertyName")
private var _DoNotDisturbAlt: ImageVector? = null
