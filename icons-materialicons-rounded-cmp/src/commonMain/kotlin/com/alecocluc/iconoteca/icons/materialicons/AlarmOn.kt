package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.AlarmOn: ImageVector
    get() {
        if (_AlarmOn != null) {
            return _AlarmOn!!
        }
        _AlarmOn = ImageVector.Builder(
            name = "AlarmOn",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(14.94f, 10.11f)
                lineToRelative(-4.4f, 4.42f)
                lineToRelative(-1.6f, -1.6f)
                arcToRelative(0.754f, 0.754f, 0f, false, false, -1.06f, 0f)
                curveToRelative(-0.29f, 0.29f, -0.29f, 0.77f, 0f, 1.06f)
                lineTo(10f, 16.11f)
                curveToRelative(0.29f, 0.29f, 0.77f, 0.29f, 1.06f, 0f)
                lineTo(16f, 11.17f)
                curveToRelative(0.29f, -0.29f, 0.29f, -0.77f, 0f, -1.06f)
                arcToRelative(0.754f, 0.754f, 0f, false, false, -1.06f, 0f)
                close()
                moveToRelative(6.24f, -5.1f)
                lineTo(18.1f, 2.45f)
                curveToRelative(-0.42f, -0.35f, -1.05f, -0.3f, -1.41f, 0.13f)
                curveToRelative(-0.35f, 0.42f, -0.29f, 1.05f, 0.13f, 1.41f)
                lineToRelative(3.07f, 2.56f)
                curveToRelative(0.42f, 0.35f, 1.05f, 0.3f, 1.41f, -0.13f)
                arcToRelative(1f, 1f, 0f, false, false, -0.12f, -1.41f)
                close()
                moveTo(4.1f, 6.55f)
                lineToRelative(3.07f, -2.56f)
                curveToRelative(0.43f, -0.36f, 0.49f, -0.99f, 0.13f, -1.41f)
                arcToRelative(0.988f, 0.988f, 0f, false, false, -1.4f, -0.13f)
                lineTo(2.82f, 5.01f)
                arcToRelative(1f, 1f, 0f, false, false, -0.12f, 1.41f)
                curveToRelative(0.35f, 0.43f, 0.98f, 0.48f, 1.4f, 0.13f)
                close()
                moveTo(12f, 4f)
                arcToRelative(9f, 9f, 0f, true, false, 0.001f, 18.001f)
                arcTo(9f, 9f, 0f, false, false, 12f, 4f)
                close()
                moveToRelative(0f, 16f)
                curveToRelative(-3.86f, 0f, -7f, -3.14f, -7f, -7f)
                reflectiveCurveToRelative(3.14f, -7f, 7f, -7f)
                reflectiveCurveToRelative(7f, 3.14f, 7f, 7f)
                reflectiveCurveToRelative(-3.14f, 7f, -7f, 7f)
                close()
            }
        }.build()
        return _AlarmOn!!
    }

@Suppress("ObjectPropertyName")
private var _AlarmOn: ImageVector? = null
