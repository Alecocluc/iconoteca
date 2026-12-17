package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderOpen28: ImageVector
    get() {
        if (_FolderOpen28 != null) {
            return _FolderOpen28!!
        }
        _FolderOpen28 = ImageVector.Builder(
            name = "FolderOpen28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.75f, 3f)
                arcTo(3.75f, 3.75f, 0f, false, false, 2f, 6.75f)
                verticalLineToRelative(11.76f)
                lineToRelative(2.65f, -5.53f)
                arcTo(5.25f, 5.25f, 0f, false, true, 9.4f, 10f)
                horizontalLineTo(23f)
                verticalLineToRelative(-0.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 19.25f, 6f)
                horizontalLineToRelative(-5.59f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.17f, -0.07f)
                lineTo(11.37f, 3.8f)
                arcTo(2.75f, 2.75f, 0f, false, false, 9.42f, 3f)
                horizontalLineTo(5.75f)
                close()
                moveTo(2.12f, 21.76f)
                lineToRelative(-0.01f, 0.03f)
                arcToRelative(1.64f, 1.64f, 0f, false, false, 1.53f, 2.2f)
                horizontalLineToRelative(15.97f)
                curveToRelative(1.34f, 0f, 2.58f, -0.7f, 3.25f, -1.86f)
                lineToRelative(3.77f, -6.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -2.38f, -4.13f)
                horizontalLineTo(9.39f)
                curveToRelative(-1.44f, 0f, -2.76f, 0.83f, -3.38f, 2.13f)
                lineToRelative(-3.85f, 8.02f)
                lineToRelative(-0.04f, 0.11f)
                close()
            }
        }.build()
        return _FolderOpen28!!
    }

@Suppress("ObjectPropertyName")
private var _FolderOpen28: ImageVector? = null
