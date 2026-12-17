package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowWrap32: ImageVector
    get() {
        if (_ArrowWrap32 != null) {
            return _ArrowWrap32!!
        }
        _ArrowWrap32 = ImageVector.Builder(
            name = "ArrowWrap32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(19.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                horizontalLineToRelative(-15f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                horizontalLineToRelative(18.09f)
                lineToRelative(-1.3f, -1.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, -1.4f)
                lineToRelative(3f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineToRelative(-3f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, -1.4f)
                lineToRelative(1.3f, -1.3f)
                horizontalLineTo(8.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, -11f)
                horizontalLineToRelative(15f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, -7f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
        }.build()
        return _ArrowWrap32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowWrap32: ImageVector? = null
