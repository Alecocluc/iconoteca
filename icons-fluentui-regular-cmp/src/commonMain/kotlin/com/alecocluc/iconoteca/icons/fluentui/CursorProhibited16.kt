package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CursorProhibited16: ImageVector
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
                horizontalLineTo(11.97f)
                lineToRelative(-0.02f, -0.02f)
                curveToRelative(0.35f, -0.03f, 0.68f, -0.09f, 1f, -0.17f)
                arcToRelative(1f, 1f, 0f, false, true, -0.98f, 1.19f)
                horizontalLineTo(8.04f)
                arcToRelative(1f, 1f, 0f, false, false, -0.8f, 0.39f)
                lineTo(4.8f, 14.57f)
                arcToRelative(1f, 1f, 0f, false, true, -1.79f, -0.6f)
                verticalLineTo(3.98f)
                arcToRelative(1f, 1f, 0f, false, true, 1.6f, -0.8f)
                lineTo(6f, 4.25f)
                arcToRelative(5.6f, 5.6f, 0f, false, false, 0.1f, 1.32f)
                lineTo(4f, 4f)
                verticalLineToRelative(9.97f)
                lineToRelative(2.45f, -3.18f)
                arcTo(2f, 2f, 0f, false, true, 8.04f, 10f)
                horizontalLineToRelative(3.46f)
                close()
            }
        }.build()
        return _CursorProhibited16!!
    }

@Suppress("ObjectPropertyName")
private var _CursorProhibited16: ImageVector? = null
