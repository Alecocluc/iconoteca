package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextUnderlineCharacterU24: ImageVector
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
                moveTo(8.5f, 4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineTo(12f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                verticalLineTo(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineTo(12f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                verticalLineTo(4.75f)
                close()
                moveTo(6.75f, 18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(6.75f)
                close()
            }
        }.build()
        return _TextUnderlineCharacterU24!!
    }

@Suppress("ObjectPropertyName")
private var _TextUnderlineCharacterU24: ImageVector? = null
