package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.ScreenLockLandscape: ImageVector
    get() {
        if (_ScreenLockLandscape != null) {
            return _ScreenLockLandscape!!
        }
        _ScreenLockLandscape = ImageVector.Builder(
            name = "ScreenLockLandscape",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 5f)
                horizontalLineTo(1f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(22f)
                verticalLineTo(5f)
                close()
                moveToRelative(-4f, 12f)
                horizontalLineTo(5f)
                verticalLineTo(7f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(10f)
                close()
                moveTo(9f, 16f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-0.9f)
                curveToRelative(0f, -1f, -0.69f, -1.92f, -1.68f, -2.08f)
                curveTo(11.07f, 7.83f, 10f, 8.79f, 10f, 10f)
                verticalLineToRelative(1f)
                horizontalLineTo(9f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(1.8f, -6f)
                curveToRelative(0f, -0.66f, 0.54f, -1.2f, 1.2f, -1.2f)
                reflectiveCurveToRelative(1.2f, 0.54f, 1.2f, 1.2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-2.4f)
                verticalLineToRelative(-1f)
                close()
            }
        }.build()
        return _ScreenLockLandscape!!
    }

@Suppress("ObjectPropertyName")
private var _ScreenLockLandscape: ImageVector? = null
