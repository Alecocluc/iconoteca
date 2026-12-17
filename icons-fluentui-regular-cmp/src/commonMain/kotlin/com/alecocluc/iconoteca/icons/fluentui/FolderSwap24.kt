package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FolderSwap24: ImageVector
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
                moveTo(3.5f, 8f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(2.88f)
                curveToRelative(0.2f, 0f, 0.39f, 0.08f, 0.53f, 0.22f)
                lineToRelative(1.53f, 1.53f)
                lineToRelative(-1.53f, 1.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.53f, 0.22f)
                horizontalLineTo(3.5f)
                close()
                moveToRelative(1.75f, -5f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 6.25f)
                verticalLineToRelative(11.5f)
                curveTo(2f, 19.55f, 3.46f, 21f, 5.25f, 21f)
                horizontalLineToRelative(7.28f)
                lineToRelative(-1.02f, -1.01f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -0.34f, -0.49f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(4.63f)
                curveToRelative(0.6f, 0f, 1.17f, -0.24f, 1.59f, -0.66f)
                lineTo(11.56f, 7f)
                horizontalLineToRelative(7.19f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(5.92f)
                curveToRelative(0.18f, 0.08f, 0.34f, 0.2f, 0.49f, 0.34f)
                lineTo(22f, 16.03f)
                verticalLineTo(8.75f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                horizontalLineToRelative(-7.19f)
                lineTo(9.72f, 3.66f)
                curveToRelative(-0.42f, -0.42f, -1f, -0.66f, -1.6f, -0.66f)
                horizontalLineTo(5.26f)
                close()
                moveToRelative(10.53f, 13.78f)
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
