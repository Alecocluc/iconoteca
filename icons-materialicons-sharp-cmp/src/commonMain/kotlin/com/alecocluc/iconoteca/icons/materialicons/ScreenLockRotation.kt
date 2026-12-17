package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.ScreenLockRotation: ImageVector
    get() {
        if (_ScreenLockRotation != null) {
            return _ScreenLockRotation!!
        }
        _ScreenLockRotation = ImageVector.Builder(
            name = "ScreenLockRotation",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.52f, 21.48f)
                arcTo(10.487f, 10.487f, 0f, false, true, 1.55f, 13f)
                horizontalLineTo(0.05f)
                curveTo(0.56f, 19.16f, 5.71f, 24f, 12f, 24f)
                lineToRelative(0.66f, -0.03f)
                lineToRelative(-3.81f, -3.82f)
                lineToRelative(-1.33f, 1.33f)
                close()
                moveTo(20.05f, 4f)
                verticalLineToRelative(-0.36f)
                curveToRelative(0f, -1.31f, -0.94f, -2.5f, -2.24f, -2.63f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.76f, 2.49f)
                verticalLineTo(4f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(7f)
                verticalLineTo(4f)
                horizontalLineToRelative(-1f)
                close()
                moveToRelative(-0.8f, 0f)
                horizontalLineToRelative(-3.4f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.94f, 0.76f, -1.7f, 1.7f, -1.7f)
                reflectiveCurveToRelative(1.7f, 0.76f, 1.7f, 1.7f)
                verticalLineTo(4f)
                close()
                moveToRelative(0.48f, 7.2f)
                lineToRelative(-1.41f, 1.41f)
                lineToRelative(2.22f, 2.22f)
                lineToRelative(-5.66f, 5.66f)
                lineTo(3.56f, 9.17f)
                lineToRelative(5.66f, -5.66f)
                lineToRelative(2.1f, 2.1f)
                lineToRelative(1.41f, -1.41f)
                lineTo(9.22f, 0.69f)
                lineTo(0.74f, 9.17f)
                lineToRelative(14.14f, 14.14f)
                lineToRelative(8.48f, -8.48f)
                close()
            }
        }.build()
        return _ScreenLockRotation!!
    }

@Suppress("ObjectPropertyName")
private var _ScreenLockRotation: ImageVector? = null
