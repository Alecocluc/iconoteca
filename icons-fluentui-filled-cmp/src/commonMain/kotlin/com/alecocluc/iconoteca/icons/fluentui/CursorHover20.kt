package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CursorHover20: ImageVector
    get() {
        if (_CursorHover20 != null) {
            return _CursorHover20!!
        }
        _CursorHover20 = ImageVector.Builder(
            name = "CursorHover20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-4.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.56f, -1.06f)
                lineToRelative(5f, 5f)
                curveToRelative(0.11f, 0.11f, 0.2f, 0.24f, 0.28f, 0.38f)
                arcTo(2f, 2f, 0f, false, false, 18f, 13f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4f)
                close()
                moveToRelative(6.85f, 6.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.85f, 0.35f)
                verticalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.91f, 0.29f)
                lineToRelative(1.57f, -2.25f)
                lineToRelative(2.94f, 0.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.43f, -0.84f)
                lineToRelative(-5f, -5f)
                close()
                moveTo(11f, 15.9f)
                verticalLineToRelative(-4.2f)
                lineToRelative(3.07f, 3.06f)
                lineToRelative(-1.74f, -0.26f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.49f, 0.2f)
                lineToRelative(-0.84f, 1.2f)
                close()
            }
        }.build()
        return _CursorHover20!!
    }

@Suppress("ObjectPropertyName")
private var _CursorHover20: ImageVector? = null
