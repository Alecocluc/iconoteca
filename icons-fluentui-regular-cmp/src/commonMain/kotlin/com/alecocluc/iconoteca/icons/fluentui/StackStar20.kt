package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StackStar20: ImageVector
    get() {
        if (_StackStar20 != null) {
            return _StackStar20!!
        }
        _StackStar20 = ImageVector.Builder(
            name = "StackStar20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 4.75f)
                curveToRelative(0.19f, 0f, 0.36f, 0.1f, 0.44f, 0.27f)
                lineToRelative(0.88f, 1.68f)
                lineToRelative(1.74f, 0.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.25f, 0.9f)
                lineToRelative(-1.25f, 1f)
                lineToRelative(0.43f, 1.84f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.75f, 0.54f)
                lineTo(8f, 10.14f)
                lineToRelative(-1.74f, 1.04f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.75f, -0.54f)
                lineToRelative(0.43f, -1.85f)
                lineToRelative(-1.25f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.25f, -0.88f)
                lineToRelative(1.74f, -0.21f)
                lineToRelative(0.88f, -1.68f)
                arcTo(0.5f, 0.5f, 0f, false, true, 8f, 4.75f)
                close()
                moveTo(2f, 5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                close()
                moveToRelative(2f, -1f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(4f)
                close()
                moveToRelative(2f, 11f)
                arcToRelative(2f, 2f, 0f, false, true, -1.73f, -1f)
                horizontalLineTo(12f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(5.27f)
                curveToRelative(0.6f, 0.34f, 1f, 0.99f, 1f, 1.73f)
                verticalLineToRelative(4f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(6f)
                close()
                moveToRelative(2f, 2f)
                arcToRelative(2f, 2f, 0f, false, true, -1.73f, -1f)
                horizontalLineTo(12f)
                arcToRelative(5f, 5f, 0f, false, false, 5f, -5f)
                verticalLineTo(7.27f)
                curveToRelative(0.6f, 0.34f, 1f, 0.99f, 1f, 1.73f)
                verticalLineToRelative(2f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(8f)
                close()
            }
        }.build()
        return _StackStar20!!
    }

@Suppress("ObjectPropertyName")
private var _StackStar20: ImageVector? = null
