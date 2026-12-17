package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextHeader124: ImageVector
    get() {
        if (_TextHeader124 != null) {
            return _TextHeader124!!
        }
        _TextHeader124 = ImageVector.Builder(
            name = "TextHeader124",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.18f, 5.02f)
                arcTo(1f, 1f, 0f, false, true, 21f, 6.03f)
                verticalLineTo(18f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(9.61f)
                arcToRelative(5.66f, 5.66f, 0f, false, true, -2.18f, 1.34f)
                arcToRelative(1f, 1f, 0f, false, true, -0.64f, -1.9f)
                curveToRelative(1.13f, -0.37f, 2.19f, -1.33f, 2.86f, -3.34f)
                arcToRelative(1f, 1f, 0f, false, true, 1.14f, -0.7f)
                close()
                moveTo(3f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(6f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-5f)
                horizontalLineTo(4f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
        }.build()
        return _TextHeader124!!
    }

@Suppress("ObjectPropertyName")
private var _TextHeader124: ImageVector? = null
