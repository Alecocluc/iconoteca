package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CursorHover16: ImageVector
    get() {
        if (_CursorHover16 != null) {
            return _CursorHover16!!
        }
        _CursorHover16 = ImageVector.Builder(
            name = "CursorHover16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, -1.16f, 1.82f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.28f, -0.38f)
                lineToRelative(-0.45f, -0.45f)
                arcTo(1f, 1f, 0f, false, false, 14f, 10f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(1f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                close()
                moveToRelative(7.85f, 3.15f)
                arcTo(0.5f, 0.5f, 0f, false, false, 8f, 8.5f)
                verticalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.9f, 0.3f)
                lineToRelative(1.35f, -1.8f)
                horizontalLineToRelative(2.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, -0.85f)
                lineToRelative(-4f, -4f)
                close()
                moveTo(9f, 13f)
                verticalLineTo(9.7f)
                lineToRelative(2.3f, 2.3f)
                horizontalLineTo(10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.2f)
                lineTo(9f, 13f)
                close()
            }
        }.build()
        return _CursorHover16!!
    }

@Suppress("ObjectPropertyName")
private var _CursorHover16: ImageVector? = null
