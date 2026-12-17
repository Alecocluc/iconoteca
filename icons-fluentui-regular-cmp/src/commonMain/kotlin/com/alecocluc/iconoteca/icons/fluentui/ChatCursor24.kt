package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatCursor24: ImageVector
    get() {
        if (_ChatCursor24 != null) {
            return _ChatCursor24!!
        }
        _ChatCursor24 = ImageVector.Builder(
            name = "ChatCursor24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 11f)
                arcToRelative(1f, 1f, 0f, false, true, 1.6f, -0.8f)
                lineToRelative(8f, 6f)
                arcTo(1f, 1f, 0f, false, true, 21f, 18f)
                horizontalLineToRelative(-4.4f)
                arcToRelative(1f, 1f, 0f, false, false, -0.88f, 0.53f)
                lineToRelative(-1.84f, 3.44f)
                curveToRelative(-0.49f, 0.92f, -1.88f, 0.57f, -1.88f, -0.47f)
                verticalLineTo(11f)
                close()
                moveTo(10f, 1f)
                arcToRelative(8f, 8f, 0f, false, true, 7.47f, 10.85f)
                lineToRelative(-1.26f, -0.94f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, -11.88f, 1.27f)
                curveToRelative(0.1f, 0.16f, 0.12f, 0.36f, 0.07f, 0.55f)
                lineToRelative(-0.62f, 2.49f)
                lineToRelative(2.5f, -0.62f)
                lineToRelative(0.13f, -0.03f)
                curveToRelative(0.14f, 0f, 0.29f, 0.03f, 0.41f, 0.1f)
                arcToRelative(6.47f, 6.47f, 0f, false, false, 4.18f, 0.75f)
                verticalLineToRelative(1.52f)
                arcToRelative(8.07f, 8.07f, 0f, false, true, -4.64f, -0.82f)
                lineToRelative(-3.43f, 0.86f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.9f, -0.91f)
                lineToRelative(0.85f, -3.43f)
                arcTo(8f, 8f, 0f, false, true, 10f, 1f)
                close()
            }
        }.build()
        return _ChatCursor24!!
    }

@Suppress("ObjectPropertyName")
private var _ChatCursor24: ImageVector? = null
