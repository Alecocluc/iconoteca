package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowDownRight24: ImageVector
    get() {
        if (_ArrowDownRight24 != null) {
            return _ArrowDownRight24!!
        }
        _ArrowDownRight24 = ImageVector.Builder(
            name = "ArrowDownRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 21f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(6.59f)
                lineTo(3.29f, 4.7f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, -1.4f)
                lineTo(19f, 17.58f)
                verticalLineTo(11f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-9f)
                close()
            }
        }.build()
        return _ArrowDownRight24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownRight24: ImageVector? = null
