package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextUnderlineCharacterU16: ImageVector
    get() {
        if (_TextUnderlineCharacterU16 != null) {
            return _TextUnderlineCharacterU16!!
        }
        _TextUnderlineCharacterU16 = ImageVector.Builder(
            name = "TextUnderlineCharacterU16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineTo(7.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 7f, 0f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineTo(7.5f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                verticalLineTo(2.75f)
                close()
                moveTo(4.75f, 12.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-6.5f)
                close()
            }
        }.build()
        return _TextUnderlineCharacterU16!!
    }

@Suppress("ObjectPropertyName")
private var _TextUnderlineCharacterU16: ImageVector? = null
