package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextUnderline24: ImageVector
    get() {
        if (_TextUnderline24 != null) {
            return _TextUnderline24!!
        }
        _TextUnderline24 = ImageVector.Builder(
            name = "TextUnderline24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 4.5f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 3.46f, 1.32f, 5f, 4.25f, 5f)
                curveToRelative(2.93f, 0f, 4.25f, -1.54f, 4.25f, -5f)
                verticalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 4.54f, -2.18f, 7f, -6.25f, 7f)
                curveToRelative(-4.08f, 0f, -6.25f, -2.46f, -6.25f, -7f)
                verticalLineToRelative(-6f)
                close()
                moveTo(7f, 21f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(10.5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _TextUnderline24!!
    }

@Suppress("ObjectPropertyName")
private var _TextUnderline24: ImageVector? = null
