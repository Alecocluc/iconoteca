package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NoteEdit24: ImageVector
    get() {
        if (_NoteEdit24 != null) {
            return _NoteEdit24!!
        }
        _NoteEdit24 = ImageVector.Builder(
            name = "NoteEdit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 17.75f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(4.92f)
                lineToRelative(0.35f, -1.42f)
                curveToRelative(0.16f, -0.65f, 0.5f, -1.24f, 0.97f, -1.72f)
                lineToRelative(5.9f, -5.9f)
                arcToRelative(3.28f, 3.28f, 0f, false, true, 2.61f, -0.95f)
                verticalLineTo(6.25f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(11f)
                verticalLineToRelative(4.75f)
                curveTo(11f, 9.55f, 9.54f, 11f, 7.75f, 11f)
                horizontalLineTo(3f)
                verticalLineToRelative(6.75f)
                close()
                moveTo(9.5f, 3.44f)
                lineTo(3.44f, 9.5f)
                horizontalLineToRelative(4.31f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(3.44f)
                close()
                moveToRelative(9.6f, 9.23f)
                lineToRelative(-5.9f, 5.9f)
                curveToRelative(-0.35f, 0.35f, -0.6f, 0.78f, -0.7f, 1.25f)
                lineToRelative(-0.47f, 1.83f)
                curveToRelative(-0.2f, 0.8f, 0.53f, 1.52f, 1.32f, 1.32f)
                lineToRelative(1.83f, -0.46f)
                curveToRelative(0.47f, -0.12f, 0.9f, -0.36f, 1.25f, -0.7f)
                lineToRelative(5.9f, -5.9f)
                arcToRelative(2.29f, 2.29f, 0f, false, false, -3.23f, -3.24f)
                close()
            }
        }.build()
        return _NoteEdit24!!
    }

@Suppress("ObjectPropertyName")
private var _NoteEdit24: ImageVector? = null
