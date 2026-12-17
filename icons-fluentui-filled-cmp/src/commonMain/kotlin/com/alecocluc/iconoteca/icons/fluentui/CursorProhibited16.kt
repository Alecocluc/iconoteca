package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CursorProhibited16: ImageVector
    get() {
        if (_CursorProhibited16 != null) {
            return _CursorProhibited16!!
        }
        _CursorProhibited16 = ImageVector.Builder(
            name = "CursorProhibited16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 4.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -9f, 0f)
                close()
                moveToRelative(1f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 5.6f, -2.8f)
                lineTo(8.7f, 6.6f)
                arcTo(3.48f, 3.48f, 0f, false, true, 8f, 4.5f)
                close()
                moveTo(11.5f, 8f)
                curveToRelative(-0.79f, 0f, -1.51f, -0.26f, -2.1f, -0.7f)
                lineToRelative(4.9f, -4.9f)
                arcTo(3.5f, 3.5f, 0f, false, true, 11.5f, 8f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 1.48f, -0.2f)
                arcTo(1f, 1f, 0f, false, true, 12f, 11f)
                horizontalLineTo(8.05f)
                arcToRelative(1f, 1f, 0f, false, false, -0.79f, 0.4f)
                lineTo(4.8f, 14.6f)
                arcTo(1f, 1f, 0f, false, true, 3f, 14f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1.6f, -0.8f)
                lineTo(6f, 4.25f)
                verticalLineToRelative(0.25f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 5.5f, 5.5f)
                close()
            }
        }.build()
        return _CursorProhibited16!!
    }

@Suppress("ObjectPropertyName")
private var _CursorProhibited16: ImageVector? = null
