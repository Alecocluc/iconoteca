package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.MonitorHeart: ImageVector
    get() {
        if (_MonitorHeart != null) {
            return _MonitorHeart!!
        }
        _MonitorHeart = ImageVector.Builder(
            name = "MonitorHeart",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.11f, 12.45f)
                lineTo(14f, 10.24f)
                lineToRelative(-3.11f, 6.21f)
                curveToRelative(-0.16f, 0.34f, -0.51f, 0.55f, -0.89f, 0.55f)
                reflectiveCurveToRelative(-0.73f, -0.21f, -0.89f, -0.55f)
                lineTo(7.38f, 13f)
                horizontalLineTo(2f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-6f)
                curveToRelative(-0.38f, 0f, -0.73f, -0.21f, -0.89f, -0.55f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 4f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(6f)
                curveToRelative(0.38f, 0f, 0.73f, 0.21f, 0.89f, 0.55f)
                lineTo(10f, 13.76f)
                lineToRelative(3.11f, -6.21f)
                curveToRelative(0.34f, -0.68f, 1.45f, -0.68f, 1.79f, 0f)
                lineTo(16.62f, 11f)
                horizontalLineTo(22f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
            }
        }.build()
        return _MonitorHeart!!
    }

@Suppress("ObjectPropertyName")
private var _MonitorHeart: ImageVector? = null
