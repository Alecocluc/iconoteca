package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextT32: ImageVector
    get() {
        if (_TextT32 != null) {
            return _TextT32!!
        }
        _TextT32 = ImageVector.Builder(
            name = "TextT32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 5.25f)
                curveTo(6f, 4.56f, 6.56f, 4f, 7.25f, 4f)
                horizontalLineToRelative(17.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(3.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineTo(6.5f)
                horizontalLineToRelative(-6.25f)
                verticalLineToRelative(19f)
                horizontalLineToRelative(1.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-19f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(2.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _TextT32!!
    }

@Suppress("ObjectPropertyName")
private var _TextT32: ImageVector? = null
