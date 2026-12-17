package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextLineSpacing24: ImageVector
    get() {
        if (_TextLineSpacing24 != null) {
            return _TextLineSpacing24!!
        }
        _TextLineSpacing24 = ImageVector.Builder(
            name = "TextLineSpacing24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 13f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4.59f)
                lineToRelative(0.3f, -0.3f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, 1.42f)
                lineToRelative(-2f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, -1.42f)
                lineToRelative(0.3f, 0.3f)
                verticalLineTo(14f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(-9f, 4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(7f)
                close()
                moveToRelative(4f, -6f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(11f)
                close()
                moveToRelative(5f, -9f)
                arcToRelative(1f, 1f, 0f, false, true, 0.7f, 0.3f)
                lineToRelative(2f, 2f)
                arcToRelative(1f, 1f, 0f, true, true, -1.4f, 1.4f)
                lineToRelative(-0.3f, -0.29f)
                verticalLineTo(10f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(5.41f)
                lineToRelative(-0.3f, 0.3f)
                arcToRelative(1f, 1f, 0f, true, true, -1.4f, -1.42f)
                lineToRelative(2f, -2f)
                arcTo(1f, 1f, 0f, false, true, 19f, 2f)
                close()
                moveToRelative(-9f, 3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(7f)
                close()
            }
        }.build()
        return _TextLineSpacing24!!
    }

@Suppress("ObjectPropertyName")
private var _TextLineSpacing24: ImageVector? = null
