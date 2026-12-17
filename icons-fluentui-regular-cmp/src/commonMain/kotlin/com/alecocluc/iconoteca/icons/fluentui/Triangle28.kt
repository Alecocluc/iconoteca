package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Triangle28: ImageVector
    get() {
        if (_Triangle28 != null) {
            return _Triangle28!!
        }
        _Triangle28 = ImageVector.Builder(
            name = "Triangle28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.03f, 4.16f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 3.94f, 0f)
                lineToRelative(8.96f, 16.13f)
                arcTo(2.5f, 2.5f, 0f, false, true, 22.75f, 24f)
                horizontalLineTo(5.25f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.18f, -3.71f)
                lineToRelative(8.96f, -16.13f)
                close()
                moveToRelative(2.63f, 0.73f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.31f, 0f)
                lineTo(4.38f, 21f)
                arcToRelative(1f, 1f, 0f, false, false, 0.87f, 1.49f)
                horizontalLineToRelative(17.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0.87f, -1.49f)
                lineTo(14.66f, 4.9f)
                close()
            }
        }.build()
        return _Triangle28!!
    }

@Suppress("ObjectPropertyName")
private var _Triangle28: ImageVector? = null
