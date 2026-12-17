package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowDownLeft32: ImageVector
    get() {
        if (_ArrowDownLeft32 != null) {
            return _ArrowDownLeft32!!
        }
        _ArrowDownLeft32 = ImageVector.Builder(
            name = "ArrowDownLeft32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 29f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(6.42f)
                lineTo(28.7f, 4.7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, -1.4f)
                lineTo(5f, 25.57f)
                verticalLineTo(15f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(13f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(13f)
                close()
            }
        }.build()
        return _ArrowDownLeft32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownLeft32: ImageVector? = null
