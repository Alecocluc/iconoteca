package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowDownRight32: ImageVector
    get() {
        if (_ArrowDownRight32 != null) {
            return _ArrowDownRight32!!
        }
        _ArrowDownRight32 = ImageVector.Builder(
            name = "ArrowDownRight32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 29f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(10.59f)
                lineTo(3.29f, 4.7f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, -1.4f)
                lineTo(27f, 25.57f)
                verticalLineTo(15f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(13f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(15f)
                close()
            }
        }.build()
        return _ArrowDownRight32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownRight32: ImageVector? = null
