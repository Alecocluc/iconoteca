package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NoteAdd16: ImageVector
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
                moveToRelative(6.5f, 0.5f)
                horizontalLineToRelative(-1.7f)
                curveToRelative(-0.1f, -0.35f, -0.24f, -0.68f, -0.4f, -1f)
                horizontalLineToRelative(2.1f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 5.5f)
                verticalLineToRelative(4.29f)
                curveToRelative(0f, 0.4f, -0.16f, 0.78f, -0.44f, 1.06f)
                lineToRelative(-3.71f, 3.71f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.06f, 0.44f)
                horizontalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 12.5f)
                verticalLineToRelative(-2.1f)
                curveToRelative(0.32f, 0.16f, 0.65f, 0.3f, 1f, 0.4f)
                verticalLineToRelative(1.7f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(9f)
                verticalLineToRelative(-2f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(2f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
                moveTo(10f, 13.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.14f, -0.1f)
                lineToRelative(3.71f, -3.71f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.1f, -0.14f)
                horizontalLineTo(12f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(1.95f)
                close()
            }
        }.build()
        return _NoteAdd16!!
    }

@Suppress("ObjectPropertyName")
private var _NoteAdd16: ImageVector? = null
