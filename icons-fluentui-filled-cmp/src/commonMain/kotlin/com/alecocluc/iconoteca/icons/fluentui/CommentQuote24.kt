package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CommentQuote24: ImageVector
    get() {
        if (_CommentQuote24 != null) {
            return _CommentQuote24!!
        }
        _CommentQuote24 = ImageVector.Builder(
            name = "CommentQuote24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 4.25f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, -1.68f, 2.18f)
                arcToRelative(8.4f, 8.4f, 0f, false, true, -0.45f, 1.61f)
                curveToRelative(-0.4f, 1f, -0.98f, 1.85f, -1.7f, 2.73f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.16f, 0.96f)
                curveToRelative(0.78f, -0.95f, 1.45f, -1.93f, 1.93f, -3.13f)
                reflectiveCurveTo(16f, 6f, 16f, 4.25f)
                close()
                moveToRelative(0.92f, 1.6f)
                arcToRelative(11.44f, 11.44f, 0f, false, true, -0.73f, 3.12f)
                arcToRelative(12.61f, 12.61f, 0f, false, true, -2.09f, 3.4f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -2.7f, -2.23f)
                arcToRelative(9.16f, 9.16f, 0f, false, false, 1.63f, -2.72f)
                arcTo(3.25f, 3.25f, 0f, false, true, 10.75f, 3f)
                horizontalLineToRelative(-5.5f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 6.25f)
                verticalLineToRelative(8.5f)
                curveTo(2f, 16.55f, 3.46f, 18f, 5.25f, 18f)
                horizontalLineTo(6f)
                verticalLineToRelative(2.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2f, 1f)
                lineTo(13f, 18f)
                horizontalLineToRelative(5.75f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(9.41f)
                arcToRelative(13.12f, 13.12f, 0f, false, true, -1.9f, 2.95f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -2.7f, -2.22f)
                arcToRelative(9.16f, 9.16f, 0f, false, false, 1.63f, -2.72f)
                curveToRelative(-0.9f, -0.2f, -1.66f, -0.78f, -2.1f, -1.57f)
                close()
                moveTo(19.75f, 2f)
                curveTo(20.99f, 2f, 22f, 3f, 22f, 4.25f)
                curveToRelative(0f, 1.75f, -0.26f, 3.14f, -0.74f, 4.35f)
                arcToRelative(11.62f, 11.62f, 0f, false, true, -1.93f, 3.13f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.16f, -0.96f)
                curveToRelative(0.72f, -0.88f, 1.3f, -1.72f, 1.7f, -2.73f)
                curveToRelative(0.19f, -0.48f, 0.34f, -1.01f, 0.45f, -1.61f)
                arcTo(2.25f, 2.25f, 0f, true, true, 19.75f, 2f)
                close()
            }
        }.build()
        return _CommentQuote24!!
    }

@Suppress("ObjectPropertyName")
private var _CommentQuote24: ImageVector? = null
