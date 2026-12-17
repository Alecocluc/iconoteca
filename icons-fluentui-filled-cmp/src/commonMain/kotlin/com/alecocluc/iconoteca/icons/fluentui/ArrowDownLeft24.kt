package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowDownLeft24: ImageVector
    get() {
        if (_ArrowDownLeft24 != null) {
            return _ArrowDownLeft24!!
        }
        _ArrowDownLeft24 = ImageVector.Builder(
            name = "ArrowDownLeft24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 21f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                horizontalLineTo(6.41f)
                lineToRelative(14.3f, -14.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, -1.4f)
                lineTo(5f, 17.58f)
                verticalLineTo(11f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(9f)
                close()
            }
        }.build()
        return _ArrowDownLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownLeft24: ImageVector? = null
