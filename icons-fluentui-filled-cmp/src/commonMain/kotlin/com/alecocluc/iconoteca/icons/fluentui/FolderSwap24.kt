package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderSwap24: ImageVector
    get() {
        if (_FolderSwap24 != null) {
            return _FolderSwap24!!
        }
        _FolderSwap24 = ImageVector.Builder(
            name = "FolderSwap24",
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
                verticalLineToRelative(7.28f)
                lineTo(20.99f, 15f)
                arcTo(1.75f, 1.75f, 0f, false, false, 18.17f, 17f)
                horizontalLineToRelative(-1.34f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.82f, -1.99f)
                lineToRelative(-2.5f, 2.5f)
                curveToRelative(-0.68f, 0.69f, -0.68f, 1.8f, 0f, 2.48f)
                lineTo(12.53f, 21f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 17.75f)
                close()
                moveToRelative(13.78f, -0.97f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-2.5f, 2.5f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-1.22f, -1.22f)
                horizontalLineToRelative(5.88f)
                lineToRelative(-1.22f, 1.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(2.5f, -2.5f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineTo(20.44f, 18f)
                horizontalLineToRelative(-5.88f)
                lineToRelative(1.22f, -1.22f)
                close()
            }
        }.build()
        return _FolderSwap24!!
    }

@Suppress("ObjectPropertyName")
private var _FolderSwap24: ImageVector? = null
