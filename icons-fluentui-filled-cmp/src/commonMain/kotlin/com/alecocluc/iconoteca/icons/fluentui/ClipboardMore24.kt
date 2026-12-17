package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClipboardMore24: ImageVector
    get() {
        if (_ClipboardMore24 != null) {
            return _ClipboardMore24!!
        }
        _ClipboardMore24 = ImageVector.Builder(
            name = "ClipboardMore24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.25f, 3.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(3.5f, -1.5f)
                horizontalLineToRelative(-3.5f)
                curveToRelative(-1.16f, 0f, -2.11f, 0.87f, -2.24f, 2f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 4f, 4f, 5f, 4f, 6.25f)
                verticalLineToRelative(13.5f)
                curveTo(4f, 20.99f, 5f, 22f, 6.25f, 22f)
                horizontalLineTo(8.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 4.5f, -1.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                curveToRelative(0f, -1.2f, 0.86f, -2.22f, 2f, -2.45f)
                verticalLineTo(6.25f)
                curveTo(20f, 5.01f, 19f, 4f, 17.75f, 4f)
                horizontalLineToRelative(-1.76f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -2.24f, -2f)
                close()
                moveTo(12f, 20.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveToRelative(3.5f, 1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveToRelative(5f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
            }
        }.build()
        return _ClipboardMore24!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardMore24: ImageVector? = null
