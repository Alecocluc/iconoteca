package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatAdd48: ImageVector
    get() {
        if (_ChatAdd48 != null) {
            return _ChatAdd48!!
        }
        _ChatAdd48 = ImageVector.Builder(
            name = "ChatAdd48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25.25f, 15.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(7.5f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(7.5f)
                verticalLineToRelative(7.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineToRelative(-7.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-7.5f)
                verticalLineToRelative(-7.5f)
                close()
                moveTo(24f, 4f)
                arcTo(20f, 20f, 0f, false, false, 6.41f, 33.53f)
                lineToRelative(-2.34f, 8.24f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 2.16f, 2.16f)
                lineToRelative(8.24f, -2.34f)
                arcTo(20f, 20f, 0f, true, false, 24f, 4f)
                close()
                moveTo(6.5f, 24f)
                arcToRelative(17.5f, 17.5f, 0f, true, true, 8.75f, 15.16f)
                curveToRelative(-0.3f, -0.17f, -0.64f, -0.21f, -0.97f, -0.12f)
                lineToRelative(-7.44f, 2.11f)
                lineToRelative(2.12f, -7.44f)
                curveToRelative(0.1f, -0.32f, 0.05f, -0.67f, -0.12f, -0.97f)
                arcTo(17.41f, 17.41f, 0f, false, true, 6.5f, 24f)
                close()
            }
        }.build()
        return _ChatAdd48!!
    }

@Suppress("ObjectPropertyName")
private var _ChatAdd48: ImageVector? = null
