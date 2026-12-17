package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatLock20: ImageVector
    get() {
        if (_ChatLock20 != null) {
            return _ChatLock20!!
        }
        _ChatLock20 = ImageVector.Builder(
            name = "ChatLock20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 10f)
                arcToRelative(8f, 8f, 0f, true, false, -16f, 0f)
                verticalLineToRelative(0.35f)
                lineToRelative(0.03f, 0.38f)
                curveToRelative(0.1f, 1.01f, 0.38f, 1.99f, 0.83f, 2.89f)
                lineToRelative(0.06f, 0.12f)
                lineToRelative(-0.9f, 3.64f)
                lineToRelative(-0.02f, 0.08f)
                verticalLineToRelative(0.08f)
                curveToRelative(0.03f, 0.3f, 0.31f, 0.52f, 0.62f, 0.45f)
                lineToRelative(3.65f, -0.91f)
                lineToRelative(0.12f, 0.06f)
                arcToRelative(7.97f, 7.97f, 0f, false, false, 4.61f, 0.8f)
                verticalLineToRelative(-1.01f)
                arcToRelative(7.06f, 7.06f, 0f, false, true, -4.42f, -0.82f)
                lineToRelative(-0.09f, -0.04f)
                lineToRelative(-0.1f, -0.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.18f, 0f)
                lineToRelative(-3.02f, 0.76f)
                lineToRelative(0.75f, -3.02f)
                lineToRelative(0.02f, -0.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.07f, -0.27f)
                arcToRelative(7f, 7f, 0f, true, true, 13.08f, -4.04f)
                curveToRelative(0.41f, 0.24f, 0.76f, 0.56f, 1.02f, 0.95f)
                lineTo(18f, 10f)
                close()
                moveToRelative(-4.5f, 2f)
                verticalLineToRelative(1f)
                horizontalLineTo(13f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-0.5f)
                verticalLineToRelative(-1f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
                moveToRelative(1f, 1f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(1f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
            }
        }.build()
        return _ChatLock20!!
    }

@Suppress("ObjectPropertyName")
private var _ChatLock20: ImageVector? = null
