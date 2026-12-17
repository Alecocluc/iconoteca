package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.ClipboardPaste32: ImageVector
    get() {
        if (_ClipboardPaste32 != null) {
            return _ClipboardPaste32!!
        }
        _ClipboardPaste32 = ImageVector.Builder(
            name = "ClipboardPaste32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.05f, 4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.45f, -2f)
                horizontalLineToRelative(7f)
                curveToRelative(1.2f, 0f, 2.22f, 0.86f, 2.45f, 2f)
                horizontalLineToRelative(1.8f)
                curveTo(24.55f, 4f, 26f, 5.46f, 26f, 7.25f)
                verticalLineToRelative(1.26f)
                lineToRelative(-0.25f, -0.01f)
                horizontalLineTo(25f)
                verticalLineTo(7.25f)
                curveTo(25f, 6.01f, 24f, 5f, 22.75f, 5f)
                horizontalLineToRelative(-1.8f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.45f, 2f)
                horizontalLineToRelative(-7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.45f, -2f)
                horizontalLineToRelative(-1.8f)
                curveTo(6.01f, 5f, 5f, 6f, 5f, 7.25f)
                verticalLineToRelative(19.5f)
                curveTo(5f, 27.99f, 6f, 29f, 7.25f, 29f)
                horizontalLineToRelative(5.82f)
                curveToRelative(0.2f, 0.36f, 0.43f, 0.7f, 0.72f, 1f)
                horizontalLineTo(7.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 4f, 26.75f)
                verticalLineTo(7.25f)
                curveTo(4f, 5.45f, 5.46f, 4f, 7.25f, 4f)
                horizontalLineToRelative(1.8f)
                close()
                moveTo(20f, 4.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                close()
                moveToRelative(-6f, 8.75f)
                curveToRelative(0f, -1.8f, 1.46f, -3.25f, 3.25f, -3.25f)
                horizontalLineToRelative(8.5f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-8.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 14f, 26.75f)
                verticalLineToRelative(-13.5f)
                close()
                moveTo(17.25f, 11f)
                curveTo(16.01f, 11f, 15f, 12f, 15f, 13.25f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(8.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-13.5f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-8.5f)
                close()
            }
        }.build()
        return _ClipboardPaste32!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardPaste32: ImageVector? = null
