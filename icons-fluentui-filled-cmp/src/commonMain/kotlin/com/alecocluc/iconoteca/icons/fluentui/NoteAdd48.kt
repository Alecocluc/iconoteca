package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NoteAdd48: ImageVector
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
                moveToRelative(-1f, 20f)
                arcTo(13f, 13f, 0f, false, false, 23.96f, 6f)
                horizontalLineToRelative(11.79f)
                curveTo(39.2f, 6f, 42f, 8.8f, 42f, 12.25f)
                verticalLineTo(26f)
                horizontalLineToRelative(-9.75f)
                arcTo(6.25f, 6.25f, 0f, false, false, 26f, 32.25f)
                verticalLineTo(42f)
                horizontalLineTo(12.25f)
                arcTo(6.25f, 6.25f, 0f, false, true, 6f, 35.75f)
                verticalLineToRelative(-11.8f)
                arcTo(12.94f, 12.94f, 0f, false, false, 13f, 26f)
                close()
                moveToRelative(28.45f, 2.5f)
                horizontalLineToRelative(-9.2f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineToRelative(9.2f)
                curveToRelative(0.68f, -0.31f, 1.3f, -0.74f, 1.85f, -1.28f)
                lineToRelative(9.82f, -9.82f)
                curveToRelative(0.54f, -0.54f, 0.97f, -1.17f, 1.28f, -1.85f)
                close()
            }
        }.build()
        return _NoteAdd48!!
    }

@Suppress("ObjectPropertyName")
private var _NoteAdd48: ImageVector? = null
