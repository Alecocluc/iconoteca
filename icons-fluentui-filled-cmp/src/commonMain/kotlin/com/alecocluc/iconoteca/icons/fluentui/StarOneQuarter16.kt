package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StarOneQuarter16: ImageVector
    get() {
        if (_StarOneQuarter16 != null) {
            return _StarOneQuarter16!!
        }
        _StarOneQuarter16 = ImageVector.Builder(
            name = "StarOneQuarter16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(6f, 4.52f)
                lineToRelative(-0.33f, 0.66f)
                lineToRelative(-3.4f, 0.5f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, -0.5f, 1.53f)
                lineToRelative(2.46f, 2.4f)
                lineTo(3.65f, 13f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, 1.3f, 0.95f)
                lineTo(6f, 13.4f)
                verticalLineTo(4.52f)
                close()
            }
        }.build()
        return _StarOneQuarter16!!
    }

@Suppress("ObjectPropertyName")
private var _StarOneQuarter16: ImageVector? = null
