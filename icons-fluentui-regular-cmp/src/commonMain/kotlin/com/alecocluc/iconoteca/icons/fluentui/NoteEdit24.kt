package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NoteEdit24: ImageVector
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
                lineToRelative(0.02f, -0.08f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(11f)
                horizontalLineToRelative(3.43f)
                arcTo(3.25f, 3.25f, 0f, false, false, 11f, 7.74f)
                verticalLineTo(4.5f)
                horizontalLineToRelative(6.75f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(4.98f)
                curveToRelative(0.48f, -0.19f, 1f, -0.26f, 1.5f, -0.22f)
                verticalLineTo(6.25f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineToRelative(-6.88f)
                curveToRelative(-0.6f, 0f, -1.17f, 0.24f, -1.59f, 0.66f)
                lineTo(3.66f, 9.28f)
                curveToRelative(-0.42f, 0.42f, -0.66f, 1f, -0.66f, 1.6f)
                verticalLineToRelative(6.87f)
                close()
                moveTo(7.75f, 9.5f)
                horizontalLineTo(5.56f)
                lineTo(9.5f, 5.56f)
                verticalLineTo(7.9f)
                curveToRelative(-0.08f, 0.9f, -0.83f, 1.61f, -1.75f, 1.61f)
                close()
                moveToRelative(11.35f, 3.17f)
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
