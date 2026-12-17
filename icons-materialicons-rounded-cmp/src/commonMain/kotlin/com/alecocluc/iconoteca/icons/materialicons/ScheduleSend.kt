package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ScheduleSend: ImageVector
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
                lineTo(4.39f, 4.58f)
                curveTo(3.73f, 4.31f, 3f, 4.79f, 3f, 5.51f)
                verticalLineToRelative(3.71f)
                curveToRelative(0f, 0.46f, 0.31f, 0.86f, 0.76f, 0.97f)
                lineTo(11f, 12f)
                lineToRelative(-7.24f, 1.81f)
                curveToRelative(-0.45f, 0.11f, -0.76f, 0.51f, -0.76f, 0.97f)
                verticalLineToRelative(3.71f)
                curveToRelative(0f, 0.72f, 0.73f, 1.2f, 1.39f, 0.92f)
                lineTo(10f, 17.05f)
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
                moveToRelative(1.29f, 7f)
                lineToRelative(-1.65f, -1.65f)
                arcToRelative(0.51f, 0.51f, 0f, false, true, -0.15f, -0.35f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                reflectiveCurveToRelative(0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(2.29f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.51f, 0f, 0.71f)
                curveToRelative(-0.19f, 0.2f, -0.5f, 0.2f, -0.7f, 0f)
                close()
            }
        }.build()
        return _ScheduleSend!!
    }

@Suppress("ObjectPropertyName")
private var _ScheduleSend: ImageVector? = null
