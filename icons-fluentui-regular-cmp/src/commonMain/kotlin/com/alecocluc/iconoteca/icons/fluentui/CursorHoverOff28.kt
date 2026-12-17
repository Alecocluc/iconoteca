package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CursorHoverOff28: ImageVector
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
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(-6f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(7.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(0.69f)
                lineToRelative(6.31f, 6.31f)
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
                verticalLineToRelative(-0.01f)
                lineTo(3.27f, 2.22f)
                close()
                moveToRelative(9.97f, 12.1f)
                lineToRelative(6.13f, 6.12f)
                lineToRelative(-2.47f, -0.35f)
                curveToRelative(-0.6f, -0.09f, -1.2f, 0.14f, -1.6f, 0.6f)
                lineToRelative(-2.06f, 2.49f)
                verticalLineTo(14.3f)
                close()
                moveTo(9.68f, 6.5f)
                lineTo(8.18f, 5f)
                horizontalLineToRelative(15.07f)
                arcTo(2.75f, 2.75f, 0f, false, true, 26f, 7.75f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 0.97f, -0.5f, 1.82f, -1.26f, 2.31f)
                lineToRelative(-1.12f, -1.12f)
                curveToRelative(0.51f, -0.16f, 0.88f, -0.63f, 0.88f, -1.19f)
                verticalLineTo(7.75f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(9.68f)
                close()
            }
        }.build()
        return _CursorHoverOff28!!
    }

@Suppress("ObjectPropertyName")
private var _CursorHoverOff28: ImageVector? = null
