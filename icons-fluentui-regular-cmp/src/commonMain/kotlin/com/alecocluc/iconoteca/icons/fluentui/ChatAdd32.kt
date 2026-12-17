package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatAdd32: ImageVector
    get() {
        if (_ChatAdd32 != null) {
            return _ChatAdd32!!
        }
        _ChatAdd32 = ImageVector.Builder(
            name = "ChatAdd32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
                moveToRelative(0f, -7f)
                arcTo(14f, 14f, 0f, false, false, 3.63f, 22.56f)
                lineTo(2.06f, 28.1f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.85f, 1.85f)
                lineToRelative(5.53f, -1.57f)
                arcTo(14f, 14f, 0f, true, false, 16f, 2f)
                close()
                moveTo(4f, 16f)
                arcToRelative(12f, 12f, 0f, true, true, 6.06f, 10.43f)
                arcToRelative(1f, 1f, 0f, false, false, -0.77f, -0.1f)
                lineToRelative(-5.06f, 1.44f)
                lineToRelative(1.44f, -5.06f)
                arcToRelative(1f, 1f, 0f, false, false, -0.1f, -0.77f)
                curveTo(4.57f, 20.2f, 4f, 18.16f, 4f, 16f)
                close()
            }
        }.build()
        return _ChatAdd32!!
    }

@Suppress("ObjectPropertyName")
private var _ChatAdd32: ImageVector? = null
