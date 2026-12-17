package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NoteAdd24: ImageVector
    get() {
        if (_NoteAdd24 != null) {
            return _NoteAdd24!!
        }
        _NoteAdd24 = ImageVector.Builder(
            name = "NoteAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 6.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveTo(7f, 7f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(7f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(6f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineTo(6f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(7f)
                close()
                moveToRelative(-0.5f, 6f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 5.48f, -10f)
                horizontalLineToRelative(5.77f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineTo(13f)
                horizontalLineToRelative(-4.75f)
                arcTo(3.25f, 3.25f, 0f, false, false, 13f, 16.25f)
                verticalLineTo(21f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineToRelative(-5.77f)
                arcTo(6.47f, 6.47f, 0f, false, false, 6.5f, 13f)
                close()
                moveToRelative(14.06f, 1.5f)
                lineToRelative(-6.06f, 6.06f)
                verticalLineToRelative(-4.31f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(4.31f)
                close()
            }
        }.build()
        return _NoteAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _NoteAdd24: ImageVector? = null
