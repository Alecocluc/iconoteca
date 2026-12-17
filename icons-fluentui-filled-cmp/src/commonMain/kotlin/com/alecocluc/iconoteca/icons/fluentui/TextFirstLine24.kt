package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextFirstLine24: ImageVector
    get() {
        if (_TextFirstLine24 != null) {
            return _TextFirstLine24!!
        }
        _TextFirstLine24 = ImageVector.Builder(
            name = "TextFirstLine24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.7f, 3.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.4f)
                lineTo(3.58f, 6f)
                lineToRelative(-1.3f, 1.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.4f)
                lineToRelative(2f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.4f)
                lineToRelative(-2f, -2f)
                close()
                moveTo(10f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(11f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(10f)
                close()
                moveToRelative(11f, 12f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(18f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                close()
                moveTo(2f, 12f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(18f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
        }.build()
        return _TextFirstLine24!!
    }

@Suppress("ObjectPropertyName")
private var _TextFirstLine24: ImageVector? = null
