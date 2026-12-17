package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CommentLink48: ImageVector
    get() {
        if (_CommentLink48 != null) {
            return _CommentLink48!!
        }
        _CommentLink48 = ImageVector.Builder(
            name = "CommentLink48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 10.25f)
                curveTo(23f, 6.8f, 25.8f, 4f, 29.25f, 4f)
                horizontalLineToRelative(1.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(3.75f, 3.75f, 0f, true, false, 0f, 7.5f)
                horizontalLineToRelative(1.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-1.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 23f, 10.25f)
                close()
                moveToRelative(22f, 0f)
                curveTo(45f, 6.8f, 42.2f, 4f, 38.75f, 4f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(1.5f)
                arcToRelative(3.75f, 3.75f, 0f, true, true, 0f, 7.5f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(1.5f)
                curveToRelative(3.45f, 0f, 6.25f, -2.8f, 6.25f, -6.25f)
                close()
                moveToRelative(-17f, 0f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(9.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-9.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
                moveToRelative(-7f, 0f)
                curveToRelative(0f, -1.55f, 0.42f, -3f, 1.14f, -4.25f)
                horizontalLineTo(11.25f)
                curveTo(7.25f, 6f, 4f, 9.25f, 4f, 13.25f)
                verticalLineToRelative(15.5f)
                curveToRelative(0f, 4f, 3.25f, 7.25f, 7.25f, 7.25f)
                horizontalLineTo(12f)
                verticalLineToRelative(5.82f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 3.55f, 1.84f)
                lineTo(26.4f, 36f)
                horizontalLineToRelative(10.35f)
                curveToRelative(4f, 0f, 7.25f, -3.25f, 7.25f, -7.25f)
                verticalLineTo(16.69f)
                arcToRelative(7.82f, 7.82f, 0f, false, true, -5f, 1.81f)
                horizontalLineTo(29f)
                curveToRelative(-4.42f, 0f, -8f, -3.7f, -8f, -8.25f)
                close()
            }
        }.build()
        return _CommentLink48!!
    }

@Suppress("ObjectPropertyName")
private var _CommentLink48: ImageVector? = null
