package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.ScheduleSend: ImageVector
    get() {
        if (_ScheduleSend != null) {
            return _ScheduleSend!!
        }
        _ScheduleSend = ImageVector.Builder(
            name = "ScheduleSend",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 10f)
                curveToRelative(0.1f, 0f, 0.19f, 0.01f, 0.28f, 0.01f)
                lineTo(3f, 4f)
                verticalLineToRelative(6f)
                lineToRelative(8f, 2f)
                lineToRelative(-8f, 2f)
                verticalLineToRelative(6f)
                lineToRelative(7f, -2.95f)
                verticalLineTo(17f)
                curveToRelative(0f, -3.86f, 3.14f, -7f, 7f, -7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 12f)
                curveToRelative(-2.76f, 0f, -5f, 2.24f, -5f, 5f)
                reflectiveCurveToRelative(2.24f, 5f, 5f, 5f)
                reflectiveCurveToRelative(5f, -2.24f, 5f, -5f)
                reflectiveCurveToRelative(-2.24f, -5f, -5f, -5f)
                close()
                moveToRelative(1.65f, 7.35f)
                lineTo(16.5f, 17.2f)
                verticalLineTo(14f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2.79f)
                lineToRelative(1.85f, 1.85f)
                lineToRelative(-0.7f, 0.71f)
                close()
            }
        }.build()
        return _ScheduleSend!!
    }

@Suppress("ObjectPropertyName")
private var _ScheduleSend: ImageVector? = null
