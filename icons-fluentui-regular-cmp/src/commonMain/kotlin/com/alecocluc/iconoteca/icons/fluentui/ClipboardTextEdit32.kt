package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClipboardTextEdit32: ImageVector
    get() {
        if (_ClipboardTextEdit32 != null) {
            return _ClipboardTextEdit32!!
        }
        _ClipboardTextEdit32 = ImageVector.Builder(
            name = "ClipboardTextEdit32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 13f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(11f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(1f, 4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(-1f, 6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(6.86f)
                lineToRelative(-1.98f, 2f)
                horizontalLineTo(11f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(3.94f, 5f)
                horizontalLineTo(8.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 7f, 26.5f)
                verticalLineToRelative(-19f)
                curveTo(7f, 6.67f, 7.67f, 6f, 8.5f, 6f)
                horizontalLineToRelative(1.67f)
                arcTo(3f, 3f, 0f, false, false, 13f, 8f)
                horizontalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, false, 2.83f, -2f)
                horizontalLineToRelative(1.67f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(7.54f)
                curveToRelative(0.62f, -0.34f, 1.3f, -0.52f, 2f, -0.54f)
                verticalLineToRelative(-7f)
                arcTo(3.5f, 3.5f, 0f, false, false, 23.5f, 4f)
                horizontalLineToRelative(-1.67f)
                arcTo(3f, 3f, 0f, false, false, 19f, 2f)
                horizontalLineToRelative(-6f)
                arcToRelative(3f, 3f, 0f, false, false, -2.83f, 2f)
                horizontalLineTo(8.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 5f, 7.5f)
                verticalLineToRelative(19f)
                arcTo(3.5f, 3.5f, 0f, false, false, 8.5f, 30f)
                horizontalLineToRelative(5f)
                curveToRelative(0f, -0.2f, 0.03f, -0.42f, 0.08f, -0.63f)
                lineToRelative(0.36f, -1.37f)
                close()
                moveTo(13f, 4f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                close()
                moveToRelative(16.14f, 16.92f)
                lineToRelative(-8.6f, 8.55f)
                curveToRelative(-0.36f, 0.35f, -0.8f, 0.6f, -1.27f, 0.72f)
                lineToRelative(-3.02f, 0.78f)
                arcToRelative(1f, 1f, 0f, false, true, -1.22f, -1.22f)
                lineToRelative(0.79f, -3.05f)
                curveToRelative(0.12f, -0.46f, 0.35f, -0.88f, 0.69f, -1.21f)
                lineToRelative(8.56f, -8.64f)
                arcToRelative(2.88f, 2.88f, 0f, true, true, 4.07f, 4.07f)
                close()
            }
        }.build()
        return _ClipboardTextEdit32!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardTextEdit32: ImageVector? = null
