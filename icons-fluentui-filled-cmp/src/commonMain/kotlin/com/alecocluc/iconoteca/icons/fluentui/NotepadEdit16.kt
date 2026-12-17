package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NotepadEdit16: ImageVector
    get() {
        if (_NotepadEdit16 != null) {
            return _NotepadEdit16!!
        }
        _NotepadEdit16 = ImageVector.Builder(
            name = "NotepadEdit16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 1f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineTo(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineTo(2f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(2.54f)
                curveToRelative(-0.5f, 0.08f, -0.98f, 0.32f, -1.37f, 0.7f)
                lineTo(10.3f, 8.1f)
                arcTo(0.5f, 0.5f, 0f, false, false, 10f, 8f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3.38f)
                lineToRelative(-2.04f, 2.04f)
                curveToRelative(-0.12f, 0.12f, -0.24f, 0.25f, -0.34f, 0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.44f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.05f, 0f, 0.1f, 0f, 0.16f, -0.03f)
                curveToRelative(-0.14f, 0.26f, -0.24f, 0.54f, -0.31f, 0.82f)
                lineTo(6.05f, 14f)
                curveToRelative(-0.1f, 0.36f, -0.06f, 0.7f, 0.07f, 1f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 13.5f)
                verticalLineToRelative(-10f)
                curveTo(3f, 2.67f, 3.67f, 2f, 4.5f, 2f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(0.5f, 4.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                close()
                moveToRelative(6.84f, 1.96f)
                arcToRelative(1.56f, 1.56f, 0f, false, true, 2.2f, 2.2f)
                lineToRelative(-4.28f, 4.29f)
                curveToRelative(-0.36f, 0.36f, -0.8f, 0.6f, -1.3f, 0.73f)
                lineToRelative(-1.2f, 0.3f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, -0.74f, -0.74f)
                lineToRelative(0.3f, -1.2f)
                curveToRelative(0.12f, -0.5f, 0.37f, -0.94f, 0.73f, -1.3f)
                lineToRelative(4.29f, -4.28f)
                close()
            }
        }.build()
        return _NotepadEdit16!!
    }

@Suppress("ObjectPropertyName")
private var _NotepadEdit16: ImageVector? = null
