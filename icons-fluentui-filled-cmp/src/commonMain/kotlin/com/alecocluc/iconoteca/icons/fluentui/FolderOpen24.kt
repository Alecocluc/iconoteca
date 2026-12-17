package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderOpen24: ImageVector
    get() {
        if (_FolderOpen24 != null) {
            return _FolderOpen24!!
        }
        _FolderOpen24 = ImageVector.Builder(
            name = "FolderOpen24",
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
                verticalLineToRelative(8.91f)
                lineToRelative(2.04f, -3.54f)
                arcTo(4.25f, 4.25f, 0f, false, true, 7.73f, 9.5f)
                horizontalLineTo(20f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                horizontalLineToRelative(-5.19f)
                lineTo(9.72f, 3.66f)
                curveToRelative(-0.42f, -0.42f, -1f, -0.66f, -1.6f, -0.66f)
                horizontalLineTo(5.26f)
                close()
                moveToRelative(2.48f, 8f)
                horizontalLineToRelative(13.01f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 1.95f, 3.37f)
                lineToRelative(-3.03f, 5.26f)
                curveToRelative(-0.5f, 0.85f, -1.4f, 1.37f, -2.38f, 1.37f)
                horizontalLineTo(4.26f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -1.95f, -3.37f)
                lineToRelative(3.03f, -5.26f)
                curveToRelative(0.5f, -0.85f, 1.4f, -1.37f, 2.39f, -1.37f)
                close()
            }
        }.build()
        return _FolderOpen24!!
    }

@Suppress("ObjectPropertyName")
private var _FolderOpen24: ImageVector? = null
