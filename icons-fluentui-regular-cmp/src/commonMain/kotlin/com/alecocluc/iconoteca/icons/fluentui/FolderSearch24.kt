package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FolderSearch24: ImageVector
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
                moveTo(5.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 6.25f)
                verticalLineToRelative(11.5f)
                curveTo(2f, 19.55f, 3.46f, 21f, 5.25f, 21f)
                horizontalLineTo(17f)
                verticalLineToRelative(-0.02f)
                arcToRelative(5.59f, 5.59f, 0f, false, true, -4.27f, -1.48f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(4.63f)
                curveToRelative(0.6f, 0f, 1.17f, -0.24f, 1.59f, -0.66f)
                lineTo(11.56f, 7f)
                horizontalLineToRelative(7.19f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(2.98f)
                arcTo(5.48f, 5.48f, 0f, false, true, 21.98f, 15f)
                horizontalLineTo(22f)
                verticalLineTo(8.75f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                horizontalLineToRelative(-7.19f)
                lineTo(9.72f, 3.66f)
                curveToRelative(-0.42f, -0.42f, -1f, -0.66f, -1.6f, -0.66f)
                horizontalLineTo(5.26f)
                close()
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
                moveToRelative(13f, 12f)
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
