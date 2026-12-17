package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FontSpaceTrackingIn20: ImageVector
    get() {
        if (_FontSpaceTrackingIn20 != null) {
            return _FontSpaceTrackingIn20!!
        }
        _FontSpaceTrackingIn20 = ImageVector.Builder(
            name = "FontSpaceTrackingIn20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 12f)
                curveToRelative(0.2f, 0f, 0.38f, -0.12f, 0.46f, -0.32f)
                lineToRelative(3.5f, -9.02f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.93f, -0.36f)
                lineTo(13f, 10.12f)
                lineTo(9.95f, 2.3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.93f, 0.36f)
                lineToRelative(3.5f, 9.02f)
                curveToRelative(0.08f, 0.2f, 0.27f, 0.32f, 0.47f, 0.32f)
                close()
                moveTo(7.46f, 2.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.93f, 0f)
                lineToRelative(-2.34f, 6f)
                verticalLineToRelative(0.03f)
                lineToRelative(-1.17f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.93f, 0.35f)
                lineTo(5.01f, 9f)
                horizontalLineToRelative(4f)
                lineToRelative(1.04f, 2.68f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.93f, -0.36f)
                lineTo(9.83f, 8.37f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.04f, -0.11f)
                lineTo(7.47f, 2.3f)
                close()
                moveTo(8.61f, 8f)
                horizontalLineTo(5.4f)
                lineTo(7f, 3.86f)
                lineTo(8.61f, 8f)
                close()
                moveTo(6.5f, 13.12f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.65f, 0.76f)
                lineTo(7.15f, 15f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3.65f)
                lineToRelative(-1.3f, 1.12f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.64f, 0.76f)
                lineToRelative(2.33f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.76f)
                lineToRelative(-2.33f, -2f)
                close()
                moveToRelative(7.72f, 4.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.06f)
                lineToRelative(-2.34f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.76f)
                lineToRelative(2.33f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.65f, 0.76f)
                lineTo(12.85f, 15f)
                horizontalLineToRelative(3.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineToRelative(-3.65f)
                lineToRelative(1.3f, 1.12f)
                curveToRelative(0.21f, 0.18f, 0.24f, 0.5f, 0.06f, 0.7f)
                close()
            }
        }.build()
        return _FontSpaceTrackingIn20!!
    }

@Suppress("ObjectPropertyName")
private var _FontSpaceTrackingIn20: ImageVector? = null
