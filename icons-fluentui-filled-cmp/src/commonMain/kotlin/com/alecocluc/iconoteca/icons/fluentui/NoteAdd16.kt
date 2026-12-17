package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NoteAdd16: ImageVector
    get() {
        if (_NoteAdd16 != null) {
            return _NoteAdd16!!
        }
        _NoteAdd16 = ImageVector.Builder(
            name = "NoteAdd16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 5.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(5f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(5f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(6f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6f)
                verticalLineTo(3.5f)
                close()
                moveTo(5.5f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 4.9f, -8f)
                horizontalLineToRelative(2.1f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 5.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(-3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(3f)
                horizontalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 12.5f)
                verticalLineToRelative(-2.1f)
                curveToRelative(0.75f, 0.38f, 1.6f, 0.6f, 2.5f, 0.6f)
                close()
                moveToRelative(4.5f, 3.98f)
                curveToRelative(0.32f, -0.04f, 0.62f, -0.19f, 0.85f, -0.42f)
                lineToRelative(3.71f, -3.71f)
                curveToRelative(0.23f, -0.23f, 0.38f, -0.53f, 0.42f, -0.85f)
                horizontalLineTo(12f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(2.98f)
                close()
            }
        }.build()
        return _NoteAdd16!!
    }

@Suppress("ObjectPropertyName")
private var _NoteAdd16: ImageVector? = null
