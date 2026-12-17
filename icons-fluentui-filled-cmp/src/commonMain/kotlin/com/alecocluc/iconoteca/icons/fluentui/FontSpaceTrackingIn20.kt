package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FontSpaceTrackingIn20: ImageVector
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
                moveTo(7.7f, 2.48f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.4f, 0f)
                lineToRelative(-3.25f, 8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.4f, 0.53f)
                lineToRelative(0.77f, -2.01f)
                horizontalLineToRelative(3.56f)
                lineToRelative(0.77f, 2.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.4f, -0.53f)
                lineTo(7.7f, 2.48f)
                close()
                moveTo(8.2f, 8f)
                horizontalLineTo(5.8f)
                lineTo(7f, 4.85f)
                lineTo(8.2f, 8f)
                close()
                moveToRelative(-1.46f, 5.19f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -0.99f, 1.12f)
                lineToRelative(0.5f, 0.44f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.5f)
                lineToRelative(-0.5f, 0.44f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1f, 1.12f)
                lineToRelative(2f, -1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.13f)
                lineToRelative(-2f, -1.74f)
                close()
                moveTo(13f, 12f)
                curveToRelative(0.31f, 0f, 0.59f, -0.2f, 0.7f, -0.48f)
                lineToRelative(3.25f, -8.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.4f, -0.53f)
                lineTo(13f, 9.15f)
                lineTo(10.45f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.4f, 0.53f)
                lineToRelative(3.25f, 8.5f)
                curveToRelative(0.11f, 0.29f, 0.39f, 0.48f, 0.7f, 0.48f)
                close()
                moveToRelative(1.31f, 5.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.05f, 0.07f)
                lineToRelative(-2f, -1.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.13f)
                lineToRelative(2f, -1.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0.98f, 1.12f)
                lineToRelative(-0.5f, 0.44f)
                horizontalLineToRelative(2.51f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2.5f)
                lineToRelative(0.5f, 0.44f)
                curveToRelative(0.3f, 0.27f, 0.34f, 0.74f, 0.06f, 1.05f)
                close()
            }
        }.build()
        return _FontSpaceTrackingIn20!!
    }

@Suppress("ObjectPropertyName")
private var _FontSpaceTrackingIn20: ImageVector? = null
