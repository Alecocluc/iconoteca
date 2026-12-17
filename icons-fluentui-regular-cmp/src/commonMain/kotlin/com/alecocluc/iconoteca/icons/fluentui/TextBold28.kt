package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextBold28: ImageVector
    get() {
        if (_TextBold28 != null) {
            return _TextBold28!!
        }
        _TextBold28 = ImageVector.Builder(
            name = "TextBold28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 4f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 4.08f, 9.19f)
                arcTo(6f, 6f, 0f, false, true, 16f, 24f)
                horizontalLineTo(8.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 7f, 22.5f)
                verticalLineToRelative(-17f)
                curveTo(7f, 4.67f, 7.67f, 4f, 8.5f, 4f)
                horizontalLineToRelative(7f)
                close()
                moveTo(10f, 21f)
                horizontalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(0f, -9f)
                horizontalLineToRelative(5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                horizontalLineTo(10f)
                verticalLineToRelative(5f)
                close()
            }
        }.build()
        return _TextBold28!!
    }

@Suppress("ObjectPropertyName")
private var _TextBold28: ImageVector? = null
