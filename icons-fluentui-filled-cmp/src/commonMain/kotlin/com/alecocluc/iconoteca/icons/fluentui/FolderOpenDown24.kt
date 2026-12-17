package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderOpenDown24: ImageVector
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
                moveTo(5.25f, 21f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 17.75f)
                verticalLineToRelative(-8.9f)
                lineToRelative(2.04f, 3.53f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, 3.69f, 2.13f)
                horizontalLineTo(20f)
                verticalLineToRelative(0.74f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-5.19f)
                lineToRelative(-1.84f, 1.85f)
                curveToRelative(-0.42f, 0.42f, -1f, 0.65f, -1.6f, 0.65f)
                horizontalLineTo(5.26f)
                close()
                moveToRelative(2.48f, -8f)
                horizontalLineToRelative(13.01f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 1.95f, -3.37f)
                lineToRelative(-3.03f, -5.26f)
                arcTo(2.75f, 2.75f, 0f, false, false, 17.28f, 3f)
                horizontalLineTo(4.26f)
                arcTo(2.25f, 2.25f, 0f, false, false, 2.3f, 6.37f)
                lineToRelative(3.03f, 5.26f)
                curveToRelative(0.5f, 0.85f, 1.4f, 1.38f, 2.39f, 1.38f)
                close()
            }
        }.build()
        return _FolderOpenDown24!!
    }

@Suppress("ObjectPropertyName")
private var _FolderOpenDown24: ImageVector? = null
