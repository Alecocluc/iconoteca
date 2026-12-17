package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NoteAdd28: ImageVector
    get() {
        if (_NoteAdd28 != null) {
            return _NoteAdd28!!
        }
        _NoteAdd28 = ImageVector.Builder(
            name = "NoteAdd28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 7.5f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -12f, 6f)
                verticalLineToRelative(7.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 6.75f, 25f)
                horizontalLineTo(15f)
                verticalLineToRelative(-6.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 18.75f, 15f)
                horizontalLineTo(25f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 21.25f, 3f)
                horizontalLineTo(13.5f)
                arcTo(7.47f, 7.47f, 0f, false, true, 15f, 7.5f)
                close()
                moveTo(16.56f, 25f)
                horizontalLineToRelative(-0.06f)
                verticalLineToRelative(-6.25f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineTo(25f)
                verticalLineToRelative(0.06f)
                lineTo(16.56f, 25f)
                close()
                moveTo(7.5f, 14f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, 0f, -13f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 0f, 13f)
                close()
                moveToRelative(0f, -11f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(8f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(8f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(7f)
                verticalLineTo(3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _NoteAdd28!!
    }

@Suppress("ObjectPropertyName")
private var _NoteAdd28: ImageVector? = null
