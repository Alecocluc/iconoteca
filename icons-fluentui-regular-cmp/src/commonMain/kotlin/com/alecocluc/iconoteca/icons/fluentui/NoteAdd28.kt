package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NoteAdd28: ImageVector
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
                moveTo(14f, 7.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-6f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(7f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(7f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(8f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(8f)
                verticalLineTo(3.5f)
                close()
                moveToRelative(13.25f, 1f)
                horizontalLineToRelative(-6.87f)
                arcTo(7.49f, 7.49f, 0f, false, false, 13.5f, 3f)
                horizontalLineToRelative(7.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 25f, 6.75f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 1f, -0.4f, 1.96f, -1.1f, 2.66f)
                lineToRelative(-6f, 6f)
                curveToRelative(-0.7f, 0.7f, -1.65f, 1.09f, -2.64f, 1.09f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 21.25f)
                verticalLineTo(13.5f)
                curveToRelative(0.46f, 0.35f, 0.96f, 0.64f, 1.5f, 0.88f)
                verticalLineToRelative(6.87f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineTo(15f)
                verticalLineToRelative(-4.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 18.75f, 15f)
                horizontalLineToRelative(4.75f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                close()
                moveTo(16.5f, 23.13f)
                curveToRelative(0.12f, -0.09f, 0.24f, -0.18f, 0.35f, -0.29f)
                lineToRelative(6f, -6f)
                curveToRelative(0.1f, -0.1f, 0.2f, -0.22f, 0.28f, -0.34f)
                horizontalLineToRelative(-4.38f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(4.38f)
                close()
            }
        }.build()
        return _NoteAdd28!!
    }

@Suppress("ObjectPropertyName")
private var _NoteAdd28: ImageVector? = null
