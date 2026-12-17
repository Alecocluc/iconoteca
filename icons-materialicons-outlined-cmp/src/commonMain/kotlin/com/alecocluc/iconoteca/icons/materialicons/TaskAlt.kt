package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.TaskAlt: ImageVector
    get() {
        if (_TaskAlt != null) {
            return _TaskAlt!!
        }
        _TaskAlt = ImageVector.Builder(
            name = "TaskAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 5.18f)
                lineTo(10.59f, 16.6f)
                lineToRelative(-4.24f, -4.24f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(2.83f, 2.83f)
                lineToRelative(10f, -10f)
                lineTo(22f, 5.18f)
                close()
                moveToRelative(-2.21f, 5.04f)
                curveToRelative(0.13f, 0.57f, 0.21f, 1.17f, 0.21f, 1.78f)
                curveToRelative(0f, 4.42f, -3.58f, 8f, -8f, 8f)
                reflectiveCurveToRelative(-8f, -3.58f, -8f, -8f)
                reflectiveCurveToRelative(3.58f, -8f, 8f, -8f)
                curveToRelative(1.58f, 0f, 3.04f, 0.46f, 4.28f, 1.25f)
                lineToRelative(1.44f, -1.44f)
                arcTo(9.9f, 9.9f, 0f, false, false, 12f, 2f)
                curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
                curveToRelative(0f, -1.19f, -0.22f, -2.33f, -0.6f, -3.39f)
                lineToRelative(-1.61f, 1.61f)
                close()
            }
        }.build()
        return _TaskAlt!!
    }

@Suppress("ObjectPropertyName")
private var _TaskAlt: ImageVector? = null
