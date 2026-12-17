package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CommentMention20: ImageVector
    get() {
        if (_CommentMention20 != null) {
            return _CommentMention20!!
        }
        _CommentMention20 = ImageVector.Builder(
            name = "CommentMention20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 1f)
                arcToRelative(4f, 4f, 0f, true, false, 1.33f, 7.77f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.34f, 0.95f)
                arcTo(5f, 5f, 0f, true, true, 20f, 5f)
                curveToRelative(0f, 1.46f, -0.9f, 2.44f, -1.97f, 2.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -1.6f, -0.84f)
                curveToRelative(-0.4f, 0.5f, -0.99f, 0.84f, -1.68f, 0.84f)
                curveToRelative(-1.3f, 0f, -2.25f, -1.18f, -2.25f, -2.5f)
                reflectiveCurveToRelative(0.95f, -2.5f, 2.25f, -2.5f)
                curveToRelative(0.48f, 0f, 0.9f, 0.16f, 1.26f, 0.42f)
                arcTo(0.5f, 0.5f, 0f, false, true, 17f, 3f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.62f, 0.16f, 1f, 0.35f, 1.22f)
                curveToRelative(0.18f, 0.2f, 0.4f, 0.29f, 0.62f, 0.28f)
                curveTo(18.4f, 6.47f, 19f, 6.04f, 19f, 5f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                close()
                moveToRelative(-0.25f, 5.5f)
                curveTo(15.38f, 6.5f, 16f, 5.9f, 16f, 5f)
                reflectiveCurveToRelative(-0.62f, -1.5f, -1.25f, -1.5f)
                reflectiveCurveToRelative(-1.25f, 0.6f, -1.25f, 1.5f)
                reflectiveCurveToRelative(0.62f, 1.5f, 1.25f, 1.5f)
                close()
                moveTo(15f, 11f)
                curveToRelative(1.1f, 0f, 2.12f, -0.3f, 3f, -0.8f)
                verticalLineToRelative(2.08f)
                arcToRelative(2.58f, 2.58f, 0f, false, true, -2.6f, 2.56f)
                horizontalLineToRelative(-4.59f)
                lineTo(6.8f, 17.8f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -0.2f)
                arcToRelative(0.98f, 0.98f, 0f, false, true, -0.2f, -0.59f)
                verticalLineToRelative(-2.17f)
                horizontalLineToRelative(-0.6f)
                arcTo(2.58f, 2.58f, 0f, false, true, 2f, 12.28f)
                verticalLineTo(5.57f)
                arcTo(2.58f, 2.58f, 0f, false, true, 4.6f, 3f)
                horizontalLineToRelative(4.74f)
                arcTo(5.99f, 5.99f, 0f, false, false, 15f, 11f)
                close()
            }
        }.build()
        return _CommentMention20!!
    }

@Suppress("ObjectPropertyName")
private var _CommentMention20: ImageVector? = null
