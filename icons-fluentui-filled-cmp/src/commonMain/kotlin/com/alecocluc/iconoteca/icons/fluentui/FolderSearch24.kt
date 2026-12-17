package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderSearch24: ImageVector
    get() {
        if (_FolderSearch24 != null) {
            return _FolderSearch24!!
        }
        _FolderSearch24 = ImageVector.Builder(
            name = "FolderSearch24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 6.25f)
                verticalLineTo(8f)
                horizontalLineToRelative(6.13f)
                curveToRelative(0.2f, 0f, 0.39f, -0.08f, 0.53f, -0.22f)
                lineToRelative(2.59f, -2.6f)
                lineToRelative(-1.53f, -1.52f)
                curveToRelative(-0.42f, -0.42f, -1f, -0.66f, -1.6f, -0.66f)
                horizontalLineTo(5.26f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 6.25f)
                close()
                moveToRelative(0f, 11.5f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(6.13f)
                curveToRelative(0.6f, 0f, 1.17f, -0.24f, 1.59f, -0.66f)
                lineToRelative(3.34f, -3.34f)
                horizontalLineToRelative(5.69f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineTo(15f)
                horizontalLineToRelative(-0.02f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -5.48f, 6f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 17.75f)
                close()
                moveTo(16.5f, 21f)
                curveToRelative(0.17f, 0f, 0.34f, 0f, 0.5f, -0.02f)
                verticalLineTo(21f)
                horizontalLineToRelative(-0.5f)
                close()
                moveToRelative(0f, -1f)
                curveToRelative(0.97f, 0f, 1.87f, -0.3f, 2.6f, -0.83f)
                lineToRelative(2.62f, 2.61f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-2.61f, -2.61f)
                arcTo(4.5f, 4.5f, 0f, true, false, 16.5f, 20f)
                close()
                moveToRelative(0f, -1.5f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, 6f)
                close()
            }
        }.build()
        return _FolderSearch24!!
    }

@Suppress("ObjectPropertyName")
private var _FolderSearch24: ImageVector? = null
