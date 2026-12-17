package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommentLightning24: ImageVector
    get() {
        if (_CommentLightning24 != null) {
            return _CommentLightning24!!
        }
        _CommentLightning24 = ImageVector.Builder(
            name = "CommentLightning24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.32f, 1f)
                horizontalLineToRelative(4.82f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.44f, 0.75f)
                lineTo(19.75f, 5f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.64f, 0f, 0.98f, 0.76f, 0.56f, 1.24f)
                lineToRelative(-4.82f, 5.51f)
                curveToRelative(-0.5f, 0.58f, -1.45f, 0.09f, -1.26f, -0.66f)
                lineTo(16.5f, 8f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.46f, -0.71f)
                lineToRelative(2.82f, -6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.46f, -0.29f)
                close()
                moveTo(5.25f, 3f)
                horizontalLineToRelative(8.7f)
                lineToRelative(-0.7f, 1.5f)
                horizontalLineToRelative(-8f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineTo(7.5f)
                verticalLineToRelative(3.75f)
                lineToRelative(5.01f, -3.75f)
                horizontalLineToRelative(6.24f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-5.5f)
                lineToRelative(1.5f, -1.7f)
                verticalLineToRelative(7.2f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-5.74f)
                lineTo(8f, 21.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2f, -1f)
                verticalLineTo(18f)
                horizontalLineToRelative(-0.75f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 14.75f)
                verticalLineToRelative(-8.5f)
                curveTo(2f, 4.45f, 3.46f, 3f, 5.25f, 3f)
                close()
            }
        }.build()
        return _CommentLightning24!!
    }

@Suppress("ObjectPropertyName")
private var _CommentLightning24: ImageVector? = null
