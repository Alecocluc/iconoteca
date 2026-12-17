package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FontDecrease24: ImageVector
    get() {
        if (_FontDecrease24 != null) {
            return _FontDecrease24!!
        }
        _FontDecrease24 = ImageVector.Builder(
            name = "FontDecrease24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.62f, 2.22f)
                arcToRelative(1f, 1f, 0f, true, false, -1.24f, 1.56f)
                lineToRelative(2.5f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 1.24f, 0f)
                lineToRelative(2.5f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, -1.24f, -1.56f)
                lineToRelative(-1.88f, 1.5f)
                lineToRelative(-1.88f, -1.5f)
                close()
                moveTo(12f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 0.92f, 0.6f)
                lineToRelative(6f, 14f)
                arcToRelative(1f, 1f, 0f, false, true, -1.84f, 0.8f)
                lineTo(15.2f, 15f)
                horizontalLineTo(8.8f)
                lineToRelative(-1.88f, 4.4f)
                arcToRelative(1f, 1f, 0f, false, true, -1.84f, -0.8f)
                lineToRelative(6f, -14f)
                arcTo(1f, 1f, 0f, false, true, 12f, 4f)
                close()
                moveToRelative(0f, 3.54f)
                lineTo(9.66f, 13f)
                horizontalLineToRelative(4.68f)
                lineTo(12f, 7.54f)
                close()
            }
        }.build()
        return _FontDecrease24!!
    }

@Suppress("ObjectPropertyName")
private var _FontDecrease24: ImageVector? = null
