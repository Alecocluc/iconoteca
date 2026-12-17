package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClipboardMore20: ImageVector
    get() {
        if (_ClipboardMore20 != null) {
            return _ClipboardMore20!!
        }
        _ClipboardMore20 = ImageVector.Builder(
            name = "ClipboardMore20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.09f, 3f)
                curveToRelative(0.2f, -0.58f, 0.76f, -1f, 1.41f, -1f)
                horizontalLineToRelative(3f)
                curveToRelative(0.65f, 0f, 1.2f, 0.42f, 1.41f, 1f)
                horizontalLineToRelative(1.59f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(10.48f)
                curveToRelative(-0.43f, 0.22f, -0.78f, 0.56f, -1f, 0.99f)
                verticalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-1.59f)
                curveToRelative(-0.2f, 0.58f, -0.76f, 1f, -1.41f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.41f, -1f)
                horizontalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(1.25f)
                curveToRelative(0f, 0.36f, 0.08f, 0.7f, 0.23f, 1f)
                horizontalLineTo(5.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 16.5f)
                verticalLineToRelative(-12f)
                curveTo(4f, 3.67f, 4.67f, 3f, 5.5f, 3f)
                horizontalLineToRelative(1.59f)
                close()
                moveTo(8.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(1.75f, 14f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                close()
                moveTo(13f, 18.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
                moveToRelative(4f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
            }
        }.build()
        return _ClipboardMore20!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardMore20: ImageVector? = null
