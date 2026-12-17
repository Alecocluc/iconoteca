package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FontSpaceTrackingOut20: ImageVector
    get() {
        if (_FontSpaceTrackingOut20 != null) {
            return _FontSpaceTrackingOut20!!
        }
        _FontSpaceTrackingOut20 = ImageVector.Builder(
            name = "FontSpaceTrackingOut20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.46f, 11.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.93f, 0f)
                lineToRelative(-3.51f, -9.02f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.93f, -0.36f)
                lineToRelative(3.04f, 7.82f)
                lineToRelative(3.04f, -7.82f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.94f, 0.36f)
                lineToRelative(-3.51f, 9.02f)
                close()
                moveTo(6f, 1.98f)
                curveToRelative(0.21f, 0f, 0.4f, 0.13f, 0.47f, 0.32f)
                lineToRelative(2.32f, 5.96f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.04f, 0.11f)
                lineToRelative(1.15f, 2.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.93f, 0.36f)
                lineTo(8f, 9f)
                horizontalLineTo(4f)
                lineToRelative(-1.04f, 2.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.93f, -0.36f)
                lineToRelative(1.17f, -3f)
                verticalLineTo(8.3f)
                lineToRelative(2.34f, -6f)
                arcTo(0.5f, 0.5f, 0f, false, true, 6f, 1.98f)
                close()
                moveTo(4.4f, 8f)
                horizontalLineTo(7.6f)
                lineToRelative(-1.6f, -4.14f)
                lineTo(4.4f, 8f)
                close()
                moveToRelative(10.39f, 5.18f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.06f)
                lineToRelative(2.33f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.76f)
                lineToRelative(-2.33f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.65f, -0.76f)
                lineToRelative(1.3f, -1.12f)
                horizontalLineTo(3.85f)
                lineToRelative(1.31f, 1.12f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.65f, 0.76f)
                lineToRelative(-2.33f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.76f)
                lineToRelative(2.33f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.65f, 0.76f)
                lineTo(3.85f, 15f)
                horizontalLineToRelative(12.3f)
                lineToRelative(-1.3f, -1.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.06f, -0.7f)
                close()
            }
        }.build()
        return _FontSpaceTrackingOut20!!
    }

@Suppress("ObjectPropertyName")
private var _FontSpaceTrackingOut20: ImageVector? = null
