package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FontSpaceTrackingOut16: ImageVector
    get() {
        if (_FontSpaceTrackingOut16 != null) {
            return _FontSpaceTrackingOut16!!
        }
        _FontSpaceTrackingOut16 = ImageVector.Builder(
            name = "FontSpaceTrackingOut16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.46f, 8.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.92f, 0f)
                lineToRelative(-2.5f, -6f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.92f, -0.4f)
                lineTo(11f, 7.2f)
                lineToRelative(2.04f, -4.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.92f, 0.4f)
                lineToRelative(-2.5f, 6f)
                close()
                moveTo(5f, 2f)
                curveToRelative(0.2f, 0f, 0.38f, 0.12f, 0.46f, 0.3f)
                lineToRelative(1.65f, 3.96f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.04f, 0.1f)
                lineToRelative(0.81f, 1.95f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.92f, 0.38f)
                lineTo(6.34f, 7f)
                horizontalLineTo(3.66f)
                lineToRelative(-0.7f, 1.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.93f, -0.4f)
                lineToRelative(0.83f, -1.98f)
                verticalLineTo(6.3f)
                lineToRelative(1.67f, -4f)
                arcTo(0.5f, 0.5f, 0f, false, true, 5f, 2f)
                close()
                moveToRelative(0.92f, 4f)
                lineTo(5f, 3.8f)
                lineTo(4.08f, 6f)
                horizontalLineToRelative(1.84f)
                close()
                moveToRelative(5.73f, 4.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.7f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineToRelative(0.64f, -0.65f)
                horizontalLineTo(3.71f)
                lineToRelative(0.64f, 0.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-0.64f, 0.65f)
                horizontalLineToRelative(8.58f)
                lineToRelative(-0.64f, -0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
            }
        }.build()
        return _FontSpaceTrackingOut16!!
    }

@Suppress("ObjectPropertyName")
private var _FontSpaceTrackingOut16: ImageVector? = null
