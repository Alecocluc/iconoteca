package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NoteAdd20: ImageVector
    get() {
        if (_NoteAdd20 != null) {
            return _NoteAdd20!!
        }
        _NoteAdd20 = ImageVector.Builder(
            name = "NoteAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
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
                horizontalLineTo(14f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 2.82f)
                verticalLineTo(10f)
                horizontalLineToRelative(-4.18f)
                arcToRelative(3f, 3f, 0f, false, false, -2.81f, 2.82f)
                lineTo(10f, 13f)
                verticalLineToRelative(4f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -2.82f)
                verticalLineTo(10.4f)
                curveToRelative(0.75f, 0.38f, 1.6f, 0.6f, 2.5f, 0.6f)
                close()
                moveToRelative(11.4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -0.36f, 0.65f)
                lineToRelative(-0.13f, 0.14f)
                lineToRelative(-4.62f, 4.62f)
                arcToRelative(2f, 2f, 0f, false, true, -0.79f, 0.5f)
                verticalLineTo(12.84f)
                arcToRelative(2f, 2f, 0f, false, true, 1.84f, -1.84f)
                lineTo(13f, 11f)
                horizontalLineToRelative(3.9f)
                close()
            }
        }.build()
        return _NoteAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _NoteAdd20: ImageVector? = null
