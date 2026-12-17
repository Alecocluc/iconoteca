package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Image48: ImageVector
    get() {
        if (_Image48 != null) {
            return _Image48!!
        }
        _Image48 = ImageVector.Builder(
            name = "Image48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26f, 17.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -9f, 0f)
                close()
                moveToRelative(4.5f, -2f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveTo(6f, 12.25f)
                curveTo(6f, 8.8f, 8.8f, 6f, 12.25f, 6f)
                horizontalLineToRelative(23.5f)
                curveTo(39.2f, 6f, 42f, 8.8f, 42f, 12.25f)
                verticalLineToRelative(23.5f)
                curveTo(42f, 39.2f, 39.2f, 42f, 35.75f, 42f)
                horizontalLineToRelative(-23.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 6f, 35.75f)
                verticalLineToRelative(-23.5f)
                close()
                moveToRelative(6.25f, -3.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineToRelative(23.5f)
                curveToRelative(0f, 0.66f, 0.17f, 1.29f, 0.47f, 1.83f)
                lineToRelative(12.56f, -12.55f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 4.95f, 0f)
                lineToRelative(12.55f, 12.55f)
                curveToRelative(0.3f, -0.54f, 0.47f, -1.17f, 0.47f, -1.83f)
                verticalLineToRelative(-23.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineToRelative(-23.5f)
                close()
                moveToRelative(24.9f, 30.73f)
                lineTo(24.7f, 26.8f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 0f)
                lineTo(10.85f, 39.23f)
                curveToRelative(0.44f, 0.17f, 0.9f, 0.27f, 1.4f, 0.27f)
                horizontalLineToRelative(23.5f)
                curveToRelative(0.5f, 0f, 0.96f, -0.1f, 1.4f, -0.27f)
                close()
            }
        }.build()
        return _Image48!!
    }

@Suppress("ObjectPropertyName")
private var _Image48: ImageVector? = null
