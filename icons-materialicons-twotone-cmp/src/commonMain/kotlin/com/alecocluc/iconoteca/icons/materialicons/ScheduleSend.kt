package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.ScheduleSend: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveToRelative(5f, 10.5f)
                lineToRelative(6f, 1.5f)
                lineToRelative(-6f, 1.5f)
                verticalLineToRelative(3.49f)
                lineToRelative(5.39f, -2.27f)
                curveToRelative(0.6f, -1.73f, 1.86f, -3.16f, 3.48f, -3.97f)
                lineTo(5f, 7.01f)
                verticalLineToRelative(3.49f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(11f, 12f)
                lineToRelative(-6f, -1.5f)
                verticalLineTo(7.01f)
                lineToRelative(8.87f, 3.74f)
                curveToRelative(0.94f, -0.47f, 2f, -0.75f, 3.13f, -0.75f)
                curveToRelative(0.1f, 0f, 0.19f, 0.01f, 0.28f, 0.01f)
                lineTo(3f, 4f)
                verticalLineToRelative(16f)
                lineToRelative(7f, -2.95f)
                verticalLineTo(17f)
                curveToRelative(0f, -0.8f, 0.14f, -1.56f, 0.39f, -2.28f)
                lineTo(5f, 16.99f)
                verticalLineTo(13.5f)
                lineToRelative(6f, -1.5f)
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
