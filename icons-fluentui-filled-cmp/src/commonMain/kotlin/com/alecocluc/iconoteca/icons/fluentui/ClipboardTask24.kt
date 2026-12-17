package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClipboardTask24: ImageVector
    get() {
        if (_ClipboardTask24 != null) {
            return _ClipboardTask24!!
        }
        _ClipboardTask24 = ImageVector.Builder(
            name = "ClipboardTask24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.75f, 2f)
                horizontalLineToRelative(-3.5f)
                curveToRelative(-1.16f, 0f, -2.11f, 0.87f, -2.24f, 2f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 4f, 4f, 5f, 4f, 6.25f)
                verticalLineToRelative(13.5f)
                curveTo(4f, 20.99f, 5f, 22f, 6.25f, 22f)
                horizontalLineToRelative(11.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(6.25f)
                curveTo(20f, 5.01f, 19f, 4f, 17.75f, 4f)
                horizontalLineToRelative(-1.76f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -2.24f, -2f)
                close()
                moveToRelative(-3.5f, 1.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(6.78f, 7.53f)
                lineToRelative(-5.5f, 5.5f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineTo(11f, 14.94f)
                lineToRelative(4.97f, -4.97f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                close()
            }
        }.build()
        return _ClipboardTask24!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardTask24: ImageVector? = null
