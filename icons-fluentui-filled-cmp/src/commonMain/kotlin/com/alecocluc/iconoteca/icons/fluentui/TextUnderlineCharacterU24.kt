package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextUnderlineCharacterU24: ImageVector
    get() {
        if (_TextUnderlineCharacterU24 != null) {
            return _TextUnderlineCharacterU24!!
        }
        _TextUnderlineCharacterU24 = ImageVector.Builder(
            name = "TextUnderlineCharacterU24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                verticalLineToRelative(6.5f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(6.5f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                verticalLineTo(5f)
                close()
                moveTo(7f, 18f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _TextUnderlineCharacterU24!!
    }

@Suppress("ObjectPropertyName")
private var _TextUnderlineCharacterU24: ImageVector? = null
