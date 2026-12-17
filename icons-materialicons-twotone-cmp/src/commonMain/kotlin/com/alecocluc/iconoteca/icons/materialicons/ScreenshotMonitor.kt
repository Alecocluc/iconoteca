package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.ScreenshotMonitor: ImageVector
    get() {
        if (_ScreenshotMonitor != null) {
            return _ScreenshotMonitor!!
        }
        _ScreenshotMonitor = ImageVector.Builder(
            name = "ScreenshotMonitor",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(4f, 17f)
                horizontalLineToRelative(16f)
                verticalLineTo(5f)
                horizontalLineTo(4f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(11f, -2.5f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(12f)
                horizontalLineTo(19f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-1.5f)
                close()
                moveTo(5f, 6f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(6.5f)
                verticalLineTo(10f)
                horizontalLineTo(5f)
                verticalLineTo(6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 3f)
                horizontalLineTo(4f)
                curveToRelative(-1.11f, 0f, -2f, 0.89f, -2f, 2f)
                verticalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(4f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
                moveToRelative(0f, 14f)
                horizontalLineTo(4f)
                verticalLineTo(5f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(12f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 7.5f)
                horizontalLineTo(9f)
                verticalLineTo(6f)
                horizontalLineTo(5f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(1.5f)
                close()
                moveTo(19f, 12f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(2.5f)
                horizontalLineTo(15f)
                verticalLineTo(16f)
                horizontalLineToRelative(4f)
                close()
            }
        }.build()
        return _ScreenshotMonitor!!
    }

@Suppress("ObjectPropertyName")
private var _ScreenshotMonitor: ImageVector? = null
