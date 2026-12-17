package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommentMultipleCheckmark24: ImageVector
    get() {
        if (_CommentMultipleCheckmark24 != null) {
            return _CommentMultipleCheckmark24!!
        }
        _CommentMultipleCheckmark24 = ImageVector.Builder(
            name = "CommentMultipleCheckmark24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 5f)
                horizontalLineToRelative(10.75f)
                curveTo(18.1f, 5f, 20f, 6.9f, 20f, 9.25f)
                verticalLineToRelative(2.25f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 1.5f, 0.88f)
                verticalLineTo(9.25f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, -5.75f, -5.75f)
                horizontalLineToRelative(-8f)
                curveToRelative(-1.15f, 0f, -2.17f, 0.6f, -2.74f, 1.5f)
                close()
                moveToRelative(14f, 4.25f)
                verticalLineToRelative(1.92f)
                arcToRelative(6.52f, 6.52f, 0f, false, false, -1.5f, -0.17f)
                verticalLineTo(9.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineTo(6.5f)
                verticalLineToRelative(2.76f)
                lineToRelative(3.76f, -2.76f)
                horizontalLineTo(11f)
                curveToRelative(0f, 0.52f, 0.06f, 1.02f, 0.17f, 1.5f)
                horizontalLineToRelative(-0.42f)
                lineToRelative(-3.76f, 2.76f)
                curveToRelative(-0.83f, 0.6f, -1.99f, 0.02f, -1.99f, -1f)
                verticalLineToRelative(-1.77f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3f, -3.24f)
                verticalLineToRelative(-6.5f)
                curveTo(2f, 7.45f, 3.46f, 6f, 5.25f, 6f)
                horizontalLineToRelative(10.5f)
                curveTo(17.55f, 6f, 19f, 7.46f, 19f, 9.25f)
                close()
                moveToRelative(4f, 8.25f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-2.15f, -2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-3.65f, 3.64f)
                lineToRelative(-1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(4f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _CommentMultipleCheckmark24!!
    }

@Suppress("ObjectPropertyName")
private var _CommentMultipleCheckmark24: ImageVector? = null
