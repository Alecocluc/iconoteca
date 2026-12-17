package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.ScubaDiving: ImageVector
    get() {
        if (_ScubaDiving != null) {
            return _ScubaDiving!!
        }
        _ScubaDiving = ImageVector.Builder(
            name = "ScubaDiving",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 13f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                close()
                moveToRelative(7.89f, -2.89f)
                lineToRelative(4.53f, -1.21f)
                lineToRelative(-0.78f, -2.9f)
                lineToRelative(-4.53f, 1.21f)
                curveToRelative(-0.8f, 0.21f, -1.28f, 1.04f, -1.06f, 1.84f)
                curveToRelative(0.22f, 0.8f, 1.04f, 1.28f, 1.84f, 1.06f)
                close()
                moveTo(20.5f, 5.9f)
                lineTo(23f, 3f)
                lineToRelative(-1f, -1f)
                lineToRelative(-3f, 3f)
                lineToRelative(-2f, 4f)
                lineToRelative(-9.48f, 2.87f)
                curveToRelative(-0.82f, 0.2f, -1.39f, 0.89f, -1.5f, 1.68f)
                lineTo(5.24f, 18f)
                lineTo(2.4f, 21.8f)
                lineTo(4f, 23f)
                lineToRelative(3f, -4f)
                lineToRelative(1.14f, -3.14f)
                lineTo(14f, 14f)
                lineToRelative(5f, -3.5f)
                lineToRelative(1.5f, -4.6f)
                close()
            }
        }.build()
        return _ScubaDiving!!
    }

@Suppress("ObjectPropertyName")
private var _ScubaDiving: ImageVector? = null
