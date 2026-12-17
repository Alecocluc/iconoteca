package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FontIncrease24: ImageVector
    get() {
        if (_FontIncrease24 != null) {
            return _FontIncrease24!!
        }
        _FontIncrease24 = ImageVector.Builder(
            name = "FontIncrease24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.62f, 5.78f)
                arcToRelative(1f, 1f, 0f, false, true, -1.24f, -1.56f)
                lineToRelative(2.5f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 1.24f, 0f)
                lineToRelative(2.5f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, -1.24f, 1.56f)
                lineToRelative(-1.88f, -1.5f)
                lineToRelative(-1.88f, 1.5f)
                close()
                moveToRelative(-3.7f, -1.17f)
                arcToRelative(1f, 1f, 0f, false, false, -1.84f, 0f)
                lineToRelative(-6f, 14f)
                arcToRelative(1f, 1f, 0f, false, false, 1.84f, 0.78f)
                lineTo(8.8f, 15f)
                horizontalLineToRelative(6.4f)
                lineToRelative(1.88f, 4.4f)
                arcToRelative(1f, 1f, 0f, false, false, 1.84f, -0.8f)
                lineToRelative(-6f, -14f)
                close()
                moveTo(12f, 7.54f)
                lineTo(14.34f, 13f)
                horizontalLineTo(9.66f)
                lineTo(12f, 7.54f)
                close()
            }
        }.build()
        return _FontIncrease24!!
    }

@Suppress("ObjectPropertyName")
private var _FontIncrease24: ImageVector? = null
