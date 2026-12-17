package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextBold28: ImageVector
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
                moveTo(15.75f, 4f)
                arcToRelative(5.75f, 5.75f, 0f, false, true, 4.5f, 9.32f)
                arcTo(5.99f, 5.99f, 0f, false, true, 16.5f, 24f)
                horizontalLineTo(8.75f)
                curveTo(7.78f, 24f, 7f, 23.22f, 7f, 22.25f)
                verticalLineTo(5.75f)
                curveTo(7f, 4.78f, 7.78f, 4f, 8.75f, 4f)
                horizontalLineToRelative(7f)
                close()
                moveTo(10.5f, 20.5f)
                horizontalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(0f, -8.5f)
                horizontalLineToRelative(5.25f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, -4.5f)
                horizontalLineTo(10.5f)
                verticalLineTo(12f)
                close()
            }
        }.build()
        return _TextBold28!!
    }

@Suppress("ObjectPropertyName")
private var _TextBold28: ImageVector? = null
