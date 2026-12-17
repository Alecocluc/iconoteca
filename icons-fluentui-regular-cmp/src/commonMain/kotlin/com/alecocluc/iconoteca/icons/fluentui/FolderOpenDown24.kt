package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FolderOpenDown24: ImageVector
    get() {
        if (_FolderOpenDown24 != null) {
            return _FolderOpenDown24!!
        }
        _FolderOpenDown24 = ImageVector.Builder(
            name = "FolderOpenDown24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 17.75f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(2.88f)
                curveToRelative(0.2f, 0f, 0.39f, -0.08f, 0.53f, -0.22f)
                lineToRelative(2.06f, -2.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.53f, -0.22f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                curveToRelative(0f, -0.09f, 0.01f, -0.17f, 0.04f, -0.25f)
                horizontalLineTo(8.72f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.25f, -1.87f)
                lineTo(3.5f, 9.72f)
                verticalLineToRelative(8.03f)
                close()
                moveTo(2f, 6.21f)
                arcTo(3.25f, 3.25f, 0f, false, true, 5.25f, 3f)
                horizontalLineToRelative(11.04f)
                curveToRelative(1.33f, 0f, 2.57f, 0.72f, 3.24f, 1.88f)
                lineToRelative(3.03f, 5.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -2.6f, 4.87f)
                curveToRelative(0.02f, 0.08f, 0.04f, 0.16f, 0.04f, 0.25f)
                curveToRelative(0f, 1.8f, -1.45f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-5.19f)
                lineToRelative(-1.84f, 1.84f)
                curveToRelative(-0.42f, 0.42f, -1f, 0.66f, -1.6f, 0.66f)
                horizontalLineTo(5.26f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 17.75f)
                verticalLineTo(6.21f)
                close()
                moveToRelative(6.72f, 7.3f)
                horizontalLineToRelative(11.03f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 1.51f, -2.63f)
                lineToRelative(-3.03f, -5.25f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -1.95f, -1.13f)
                horizontalLineTo(5.25f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -1.51f, 2.63f)
                lineToRelative(3.03f, 5.25f)
                curveToRelative(0.4f, 0.7f, 1.14f, 1.12f, 1.95f, 1.12f)
                close()
            }
        }.build()
        return _FolderOpenDown24!!
    }

@Suppress("ObjectPropertyName")
private var _FolderOpenDown24: ImageVector? = null
