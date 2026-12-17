package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowDownLeft32: ImageVector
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
                moveTo(16.75f, 29f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(7.27f)
                lineTo(28.63f, 5.13f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, -1.76f)
                lineTo(5.5f, 24.73f)
                verticalLineToRelative(-9.48f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.5f, 0f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(12.5f)
                close()
            }
        }.build()
        return _ArrowDownLeft32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownLeft32: ImageVector? = null
