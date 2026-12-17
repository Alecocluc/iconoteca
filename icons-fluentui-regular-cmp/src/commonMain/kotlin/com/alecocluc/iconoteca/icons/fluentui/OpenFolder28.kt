package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.OpenFolder28: ImageVector
    get() {
        if (_OpenFolder28 != null) {
            return _OpenFolder28!!
        }
        _OpenFolder28 = ImageVector.Builder(
            name = "OpenFolder28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 7.75f)
                arcTo(4.75f, 4.75f, 0f, false, true, 7.75f, 3f)
                horizontalLineToRelative(12.5f)
                arcTo(4.75f, 4.75f, 0f, false, true, 25f, 7.75f)
                verticalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                horizontalLineTo(7.75f)
                arcTo(3.25f, 3.25f, 0f, false, false, 4.5f, 7.75f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 1.8f, 1.46f, 3.25f, 3.25f, 3.25f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-5.5f)
                arcTo(4.75f, 4.75f, 0f, false, true, 3f, 20.25f)
                verticalLineTo(7.75f)
                close()
                moveToRelative(7.5f, 3.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-5.63f)
                lineToRelative(8.66f, 8.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineTo(12f, 13f)
                verticalLineToRelative(5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-7.5f)
                close()
            }
        }.build()
        return _OpenFolder28!!
    }

@Suppress("ObjectPropertyName")
private var _OpenFolder28: ImageVector? = null
