package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextWrapOff24: ImageVector
    get() {
        if (_TextWrapOff24 != null) {
            return _TextWrapOff24!!
        }
        _TextWrapOff24 = ImageVector.Builder(
            name = "TextWrapOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineTo(3.94f, 5f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(2.94f)
                lineToRelative(4f, 4f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(8.94f)
                lineToRelative(2.32f, 2.32f)
                lineToRelative(-1.97f, 1.97f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.42f)
                lineToRelative(2f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.42f)
                lineToRelative(-0.3f, -0.29f)
                horizontalLineToRelative(2.53f)
                lineToRelative(2.78f, 2.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveTo(14.18f, 11f)
                horizontalLineTo(19f)
                arcToRelative(4f, 4f, 0f, false, true, 2.39f, 7.2f)
                lineToRelative(-1.45f, -1.44f)
                arcTo(2f, 2f, 0f, false, false, 19f, 13f)
                horizontalLineToRelative(-2.82f)
                lineToRelative(-2f, -2f)
                close()
                moveToRelative(-4f, -4f)
                lineToRelative(-2f, -2f)
                horizontalLineTo(21f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(10.18f)
                close()
                moveTo(2f, 18f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
        }.build()
        return _TextWrapOff24!!
    }

@Suppress("ObjectPropertyName")
private var _TextWrapOff24: ImageVector? = null
