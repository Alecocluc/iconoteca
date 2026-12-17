package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClipboardLink16: ImageVector
    get() {
        if (_ClipboardLink16 != null) {
            return _ClipboardLink16!!
        }
        _ClipboardLink16 = ImageVector.Builder(
            name = "ClipboardLink16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.09f, 2f)
                curveToRelative(0.2f, -0.58f, 0.76f, -1f, 1.41f, -1f)
                horizontalLineToRelative(3f)
                curveToRelative(0.65f, 0f, 1.2f, 0.42f, 1.41f, 1f)
                horizontalLineToRelative(0.59f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(-1f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-0.59f)
                curveToRelative(-0.2f, 0.58f, -0.76f, 1f, -1.41f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.41f, -1f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(1.26f)
                curveToRelative(0.25f, 0.38f, 0.56f, 0.71f, 0.91f, 1f)
                horizontalLineTo(3.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 13.5f)
                verticalLineToRelative(-10f)
                curveTo(2f, 2.67f, 2.67f, 2f, 3.5f, 2f)
                horizontalLineToRelative(0.59f)
                close()
                moveTo(5.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(9.5f, 9.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 11.5f, 8f)
                horizontalLineToRelative(-0.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.09f, 1f)
                horizontalLineToRelative(0.16f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -0.16f, 5f)
                lineToRelative(-0.1f, 0.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.1f, 1f)
                verticalLineTo(15f)
                horizontalLineToRelative(0.2f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.3f, -3.5f)
                close()
                moveToRelative(-6f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-0.2f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0.2f, 7f)
                horizontalLineToRelative(0.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.09f, -1f)
                horizontalLineToRelative(-0.16f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0.16f, -5f)
                horizontalLineToRelative(0.09f)
                arcTo(0.5f, 0.5f, 0f, false, false, 9f, 8.5f)
                close()
                moveToRelative(2.5f, 2.5f)
                horizontalLineTo(8.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.09f, 1f)
                horizontalLineToRelative(3.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.09f, -1f)
                close()
            }
        }.build()
        return _ClipboardLink16!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardLink16: ImageVector? = null
