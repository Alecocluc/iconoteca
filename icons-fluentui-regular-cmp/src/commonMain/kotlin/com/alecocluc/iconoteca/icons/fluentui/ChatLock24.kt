package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatLock24: ImageVector
    get() {
        if (_ChatLock24 != null) {
            return _ChatLock24!!
        }
        _ChatLock24 = ImageVector.Builder(
            name = "ChatLock24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 12f)
                arcToRelative(10f, 10f, 0f, true, false, -18.89f, 4.6f)
                lineToRelative(-1.06f, 3.82f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.54f, 1.54f)
                lineToRelative(3.82f, -1.07f)
                arcToRelative(9.96f, 9.96f, 0f, false, false, 5.63f, 1.06f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -0.04f, -0.45f)
                verticalLineToRelative(-1.06f)
                arcToRelative(8.6f, 8.6f, 0f, false, true, -5.13f, -1.01f)
                lineToRelative(-0.27f, -0.15f)
                lineToRelative(-3.99f, 1.11f)
                lineToRelative(1.11f, -3.98f)
                lineToRelative(-0.15f, -0.27f)
                arcToRelative(8.5f, 8.5f, 0f, true, true, 15.88f, -5.04f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 1.47f, 2.16f)
                curveToRelative(0.05f, -0.41f, 0.08f, -0.83f, 0.08f, -1.26f)
                close()
                moveToRelative(-6f, 3f)
                horizontalLineToRelative(-0.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(6f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(21f)
                verticalLineToRelative(-1f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -5f, 0f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(1.5f, -1f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(2f, 5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
            }
        }.build()
        return _ChatLock24!!
    }

@Suppress("ObjectPropertyName")
private var _ChatLock24: ImageVector? = null
