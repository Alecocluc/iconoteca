package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FontSpaceTrackingIn28: ImageVector
    get() {
        if (_FontSpaceTrackingIn28 != null) {
            return _FontSpaceTrackingIn28!!
        }
        _FontSpaceTrackingIn28 = ImageVector.Builder(
            name = "FontSpaceTrackingIn28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.5f, 17f)
                arcToRelative(1f, 1f, 0f, false, false, 0.92f, -0.61f)
                lineToRelative(5.5f, -13f)
                arcToRelative(1f, 1f, 0f, false, false, -1.84f, -0.78f)
                lineTo(18.5f, 13.43f)
                lineTo(13.92f, 2.61f)
                arcToRelative(1f, 1f, 0f, true, false, -1.84f, 0.78f)
                lineToRelative(5.5f, 13f)
                arcToRelative(1f, 1f, 0f, false, false, 0.92f, 0.61f)
                close()
                moveTo(10.42f, 2.61f)
                arcToRelative(1f, 1f, 0f, false, false, -1.84f, 0f)
                lineToRelative(-5.5f, 13f)
                arcToRelative(1f, 1f, 0f, true, false, 1.84f, 0.78f)
                lineTo(6.35f, 13f)
                horizontalLineToRelative(6.3f)
                lineToRelative(1.43f, 3.39f)
                arcToRelative(1f, 1f, 0f, true, false, 1.84f, -0.78f)
                lineToRelative(-5.5f, -13f)
                close()
                moveToRelative(1.38f, 8.4f)
                horizontalLineTo(7.2f)
                lineToRelative(2.3f, -5.44f)
                lineTo(11.8f, 11f)
                close()
                moveToRelative(-2.16f, 8.22f)
                arcToRelative(1f, 1f, 0f, false, false, -1.28f, 1.54f)
                lineToRelative(0.88f, 0.73f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(5.24f)
                lineToRelative(-0.88f, 0.73f)
                arcToRelative(1f, 1f, 0f, false, false, 1.28f, 1.54f)
                lineToRelative(3f, -2.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.54f)
                lineToRelative(-3f, -2.5f)
                close()
                moveToRelative(10.13f, 6.41f)
                arcToRelative(1f, 1f, 0f, false, true, -1.41f, 0.13f)
                lineToRelative(-3f, -2.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.54f)
                lineToRelative(3f, -2.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1.28f, 1.54f)
                lineToRelative(-0.88f, 0.73f)
                horizontalLineToRelative(5.21f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-5.2f)
                lineToRelative(0.87f, 0.73f)
                arcToRelative(1f, 1f, 0f, false, true, 0.13f, 1.41f)
                close()
            }
        }.build()
        return _FontSpaceTrackingIn28!!
    }

@Suppress("ObjectPropertyName")
private var _FontSpaceTrackingIn28: ImageVector? = null
