package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClipboardCode20: ImageVector
    get() {
        if (_ClipboardCode20 != null) {
            return _ClipboardCode20!!
        }
        _ClipboardCode20 = ImageVector.Builder(
            name = "ClipboardCode20",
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
                verticalLineToRelative(5.88f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1f, -0.38f)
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
                horizontalLineToRelative(3.96f)
                lineToRelative(0.4f, 0.47f)
                curveToRelative(0.3f, 0.35f, 0.72f, 0.53f, 1.14f, 0.53f)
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
                moveToRelative(6.99f, 8.64f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.97f, -0.28f)
                lineToRelative(-2f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.97f, 0.28f)
                lineToRelative(2f, -7f)
                close()
                moveToRelative(-4.11f, 1.68f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.76f, -0.65f)
                lineToRelative(-1.5f, 1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.65f)
                lineToRelative(1.5f, 1.75f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.76f, -0.65f)
                lineToRelative(-1.22f, -1.42f)
                lineToRelative(1.22f, -1.43f)
                close()
                moveToRelative(5.3f, 3.56f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.06f, -0.71f)
                lineToRelative(1.22f, -1.42f)
                lineToRelative(-1.22f, -1.43f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.76f, -0.65f)
                lineToRelative(1.5f, 1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.65f)
                lineToRelative(-1.5f, 1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.06f)
                close()
            }
        }.build()
        return _ClipboardCode20!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardCode20: ImageVector? = null
