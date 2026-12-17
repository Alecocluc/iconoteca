package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextHeader124: ImageVector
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
                moveTo(19.59f, 5.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.8f, 0.08f)
                curveToRelative(-0.13f, 0.1f, -0.21f, 0.23f, -0.26f, 0.37f)
                arcToRelative(7.63f, 7.63f, 0f, false, true, -3.17f, 4.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.78f, 1.28f)
                arcToRelative(8.66f, 8.66f, 0f, false, false, 2.36f, -2.14f)
                verticalLineToRelative(9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(5.77f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.41f, -0.69f)
                close()
                moveTo(3.5f, 5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(12.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(12.5f)
                horizontalLineTo(10f)
                verticalLineToRelative(5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineTo(11f)
                horizontalLineTo(3.5f)
                verticalLineTo(5.75f)
                close()
            }
        }.build()
        return _TextHeader124!!
    }

@Suppress("ObjectPropertyName")
private var _TextHeader124: ImageVector? = null
