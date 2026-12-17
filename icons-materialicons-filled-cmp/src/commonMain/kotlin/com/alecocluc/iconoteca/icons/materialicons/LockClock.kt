package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.LockClock: ImageVector
    get() {
        if (_LockClock != null) {
            return _LockClock!!
        }
        _LockClock = ImageVector.Builder(
            name = "LockClock",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(14.5f, 14.2f)
                lineToRelative(2.9f, 1.7f)
                lineToRelative(-0.8f, 1.3f)
                lineTo(13f, 15f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(4.2f)
                close()
                moveTo(22f, 14f)
                curveToRelative(0f, 4.41f, -3.59f, 8f, -8f, 8f)
                curveToRelative(-2.02f, 0f, -3.86f, -0.76f, -5.27f, -2f)
                horizontalLineTo(4f)
                curveToRelative(-1.15f, 0f, -2f, -0.85f, -2f, -2f)
                verticalLineTo(9f)
                curveToRelative(0f, -1.12f, 0.89f, -1.96f, 2f, -2f)
                verticalLineToRelative(-0.5f)
                curveTo(4f, 4.01f, 6.01f, 2f, 8.5f, 2f)
                curveToRelative(2.34f, 0f, 4.24f, 1.79f, 4.46f, 4.08f)
                curveToRelative(0.34f, -0.05f, 0.69f, -0.08f, 1.04f, -0.08f)
                curveToRelative(4.41f, 0f, 8f, 3.59f, 8f, 8f)
                close()
                moveTo(6f, 7f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-0.74f)
                arcTo(2.509f, 2.509f, 0f, false, false, 8.5f, 4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6f, 6.5f)
                verticalLineTo(7f)
                close()
                moveToRelative(14f, 7f)
                curveToRelative(0f, -3.31f, -2.69f, -6f, -6f, -6f)
                reflectiveCurveToRelative(-6f, 2.69f, -6f, 6f)
                reflectiveCurveToRelative(2.69f, 6f, 6f, 6f)
                reflectiveCurveToRelative(6f, -2.69f, 6f, -6f)
                close()
            }
        }.build()
        return _LockClock!!
    }

@Suppress("ObjectPropertyName")
private var _LockClock: ImageVector? = null
