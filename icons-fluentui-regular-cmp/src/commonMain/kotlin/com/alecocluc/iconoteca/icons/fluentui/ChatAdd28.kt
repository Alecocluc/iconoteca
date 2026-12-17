package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatAdd28: ImageVector
    get() {
        if (_ChatAdd28 != null) {
            return _ChatAdd28!!
        }
        _ChatAdd28 = ImageVector.Builder(
            name = "ChatAdd28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.75f, 8.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(4.5f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4.5f)
                verticalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-4.5f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4.5f)
                verticalLineToRelative(-4.5f)
                close()
                moveTo(14f, 2f)
                arcTo(12f, 12f, 0f, false, false, 3.4f, 19.64f)
                lineToRelative(-1.35f, 4.77f)
                curveToRelative(-0.27f, 0.94f, 0.6f, 1.81f, 1.54f, 1.54f)
                lineToRelative(4.77f, -1.35f)
                arcTo(12f, 12f, 0f, true, false, 14f, 2f)
                close()
                moveTo(3.5f, 14f)
                arcToRelative(10.5f, 10.5f, 0f, true, true, 5.32f, 9.14f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.57f, -0.07f)
                lineTo(3.6f, 24.39f)
                lineToRelative(1.32f, -4.64f)
                curveToRelative(0.06f, -0.19f, 0.03f, -0.4f, -0.07f, -0.57f)
                arcTo(10.45f, 10.45f, 0f, false, true, 3.5f, 14f)
                close()
            }
        }.build()
        return _ChatAdd28!!
    }

@Suppress("ObjectPropertyName")
private var _ChatAdd28: ImageVector? = null
