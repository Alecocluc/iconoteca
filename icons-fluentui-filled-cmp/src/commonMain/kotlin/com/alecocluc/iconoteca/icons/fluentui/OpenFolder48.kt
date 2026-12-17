package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.OpenFolder48: ImageVector
    get() {
        if (_OpenFolder48 != null) {
            return _OpenFolder48!!
        }
        _OpenFolder48 = ImageVector.Builder(
            name = "OpenFolder48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(34.63f, 6.13f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 7.5f, 7.5f)
                verticalLineToRelative(9f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                verticalLineToRelative(-9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, -4.5f)
                horizontalLineTo(13.36f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, 4.5f)
                verticalLineToRelative(21f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, 4.5f)
                horizontalLineToRelative(9.26f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineToRelative(-9.25f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -7.5f, -7.5f)
                verticalLineToRelative(-21f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 7.5f, -7.5f)
                horizontalLineToRelative(21.24f)
                close()
                moveTo(18f, 19.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(13f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineToRelative(-9.38f)
                lineToRelative(14.44f, 14.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, 2.12f)
                lineTo(21f, 23.12f)
                verticalLineToRelative(9.38f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                verticalLineToRelative(-13f)
                close()
            }
        }.build()
        return _OpenFolder48!!
    }

@Suppress("ObjectPropertyName")
private var _OpenFolder48: ImageVector? = null
