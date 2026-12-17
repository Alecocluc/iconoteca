package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClipboardMore24: ImageVector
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
                moveTo(15.99f, 4f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -2.24f, -2f)
                horizontalLineToRelative(-3.5f)
                curveToRelative(-1.16f, 0f, -2.11f, 0.87f, -2.24f, 2f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 4f, 4f, 5f, 4f, 6.25f)
                verticalLineToRelative(13.5f)
                curveTo(4f, 20.99f, 5f, 22f, 6.25f, 22f)
                horizontalLineTo(8.5f)
                curveToRelative(-0.31f, -0.42f, -0.5f, -0.94f, -0.5f, -1.5f)
                horizontalLineTo(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(2.13f)
                curveToRelative(0.4f, 0.6f, 1.09f, 1f, 1.87f, 1f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.78f, 0f, 1.47f, -0.4f, 1.87f, -1f)
                horizontalLineToRelative(2.13f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(19f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.5f, -0.95f)
                verticalLineTo(6.25f)
                curveTo(20f, 5.01f, 19f, 4f, 17.75f, 4f)
                horizontalLineToRelative(-1.76f)
                close()
                moveToRelative(0f, 0.1f)
                lineToRelative(0.01f, 0.15f)
                verticalLineTo(4.1f)
                close()
                moveToRelative(-5.74f, -0.6f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(1.75f, 17f)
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
