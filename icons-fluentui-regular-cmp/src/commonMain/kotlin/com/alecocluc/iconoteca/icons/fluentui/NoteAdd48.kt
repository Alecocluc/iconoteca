package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NoteAdd48: ImageVector
    get() {
        if (_NoteAdd48 != null) {
            return _NoteAdd48!!
        }
        _NoteAdd48 = ImageVector.Builder(
            name = "NoteAdd48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 13f)
                arcToRelative(11f, 11f, 0f, true, true, -22f, 0f)
                arcToRelative(11f, 11f, 0f, false, true, 22f, 0f)
                close()
                moveTo(14f, 6f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(6f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-6f)
                verticalLineTo(6f)
                close()
                moveToRelative(21.75f, 2.5f)
                horizontalLineTo(25.2f)
                curveToRelative(-0.33f, -0.88f, -0.74f, -1.72f, -1.24f, -2.5f)
                horizontalLineToRelative(11.79f)
                curveTo(39.2f, 6f, 42f, 8.8f, 42f, 12.25f)
                verticalLineToRelative(13.68f)
                curveToRelative(0f, 1.66f, -0.66f, 3.25f, -1.83f, 4.42f)
                lineToRelative(-9.82f, 9.82f)
                arcTo(6.25f, 6.25f, 0f, false, true, 25.93f, 42f)
                horizontalLineTo(12.25f)
                arcTo(6.25f, 6.25f, 0f, false, true, 6f, 35.75f)
                verticalLineToRelative(-11.8f)
                curveToRelative(0.78f, 0.5f, 1.62f, 0.92f, 2.5f, 1.25f)
                verticalLineToRelative(10.55f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineTo(26f)
                verticalLineToRelative(-7.25f)
                curveTo(26f, 28.8f, 28.8f, 26f, 32.25f, 26f)
                horizontalLineToRelative(7.25f)
                verticalLineTo(12.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                close()
                moveTo(28.5f, 38.48f)
                lineToRelative(0.08f, -0.08f)
                lineToRelative(9.82f, -9.82f)
                lineToRelative(0.08f, -0.08f)
                horizontalLineToRelative(-6.23f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineToRelative(6.23f)
                close()
            }
        }.build()
        return _NoteAdd48!!
    }

@Suppress("ObjectPropertyName")
private var _NoteAdd48: ImageVector? = null
