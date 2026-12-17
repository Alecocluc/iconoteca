package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StarOneQuarter20: ImageVector
    get() {
        if (_StarOneQuarter20 != null) {
            return _StarOneQuarter20!!
        }
        _StarOneQuarter20 = ImageVector.Builder(
            name = "StarOneQuarter20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 5.14f)
                lineTo(7.17f, 6.8f)
                lineToRelative(-4.31f, 0.63f)
                arcToRelative(1f, 1f, 0f, false, false, -0.56f, 1.7f)
                lineToRelative(3.13f, 3.05f)
                lineToRelative(-0.74f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.45f, 1.05f)
                lineTo(8f, 16.56f)
                verticalLineTo(5.14f)
                close()
            }
        }.build()
        return _StarOneQuarter20!!
    }

@Suppress("ObjectPropertyName")
private var _StarOneQuarter20: ImageVector? = null
