package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CursorHoverOff28: ImageVector
    get() {
        if (_CursorHoverOff28 != null) {
            return _CursorHoverOff28!!
        }
        _CursorHoverOff28 = ImageVector.Builder(
            name = "CursorHoverOff28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(1.81f, 1.81f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 7.75f)
                verticalLineToRelative(11.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.75f, 22f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-9.5f)
                curveToRelative(0f, -0.2f, 0.04f, -0.4f, 0.1f, -0.59f)
                lineToRelative(0.9f, 0.9f)
                verticalLineToRelative(12.44f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.33f, 0.48f)
                lineToRelative(3.39f, -4.07f)
                curveToRelative(0.05f, -0.07f, 0.14f, -0.1f, 0.23f, -0.09f)
                lineToRelative(4.45f, 0.64f)
                lineToRelative(3.57f, 3.57f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineToRelative(-3.74f, -3.74f)
                lineToRelative(-0.01f, -0.01f)
                lineToRelative(-9f, -9f)
                lineToRelative(-9.75f, -9.75f)
                close()
                moveTo(8.18f, 5f)
                lineToRelative(16.56f, 16.56f)
                arcTo(2.75f, 2.75f, 0f, false, false, 26f, 19.25f)
                verticalLineTo(7.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 23.25f, 5f)
                horizontalLineTo(8.18f)
                close()
            }
        }.build()
        return _CursorHoverOff28!!
    }

@Suppress("ObjectPropertyName")
private var _CursorHoverOff28: ImageVector? = null
