package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CloudSync48: ImageVector
    get() {
        if (_CloudSync48 != null) {
            return _CloudSync48!!
        }
        _CloudSync48 = ImageVector.Builder(
            name = "CloudSync48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 6f)
                arcToRelative(12f, 12f, 0f, false, false, -11.96f, 11f)
                horizontalLineToRelative(-0.54f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 0f, 17f)
                horizontalLineTo(21f)
                arcToRelative(13f, 13f, 0f, false, true, 23.89f, -7.1f)
                arcTo(8.5f, 8.5f, 0f, false, false, 36.5f, 17f)
                horizontalLineToRelative(-0.54f)
                arcTo(12f, 12f, 0f, false, false, 24f, 6f)
                close()
                moveToRelative(-1f, 28f)
                arcToRelative(11f, 11f, 0f, true, false, 22f, 0f)
                arcToRelative(11f, 11f, 0f, false, false, -22f, 0f)
                close()
                moveToRelative(8.65f, -7.1f)
                arcTo(7f, 7f, 0f, false, true, 39f, 28.6f)
                verticalLineTo(28f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(0.57f)
                arcToRelative(5f, 5f, 0f, false, false, -7.1f, -0.04f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, -1.41f)
                arcToRelative(7f, 7f, 0f, false, true, 2.6f, -1.64f)
                close()
                moveToRelative(4.7f, 14.2f)
                arcTo(7f, 7f, 0f, false, true, 29f, 39.4f)
                verticalLineToRelative(0.6f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-0.57f)
                arcToRelative(5f, 5f, 0f, false, false, 7.1f, 0.04f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 1.41f)
                arcToRelative(7f, 7f, 0f, false, true, -2.6f, 1.64f)
                close()
            }
        }.build()
        return _CloudSync48!!
    }

@Suppress("ObjectPropertyName")
private var _CloudSync48: ImageVector? = null
