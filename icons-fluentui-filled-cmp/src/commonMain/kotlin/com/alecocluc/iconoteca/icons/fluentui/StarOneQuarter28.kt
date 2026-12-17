package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StarOneQuarter28: ImageVector
    get() {
        if (_StarOneQuarter28 != null) {
            return _StarOneQuarter28!!
        }
        _StarOneQuarter28 = ImageVector.Builder(
            name = "StarOneQuarter28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(11f, 7.36f)
                lineToRelative(-0.99f, 2f)
                lineToRelative(-6.02f, 0.88f)
                arcToRelative(1.45f, 1.45f, 0f, false, false, -0.8f, 2.47f)
                lineToRelative(4.35f, 4.24f)
                lineToRelative(-1.02f, 6f)
                curveToRelative(-0.11f, 0.63f, 0.19f, 1.18f, 0.66f, 1.47f)
                curveToRelative(0.4f, 0.26f, 0.94f, 0.32f, 1.44f, 0.05f)
                lineTo(11f, 23.22f)
                verticalLineTo(7.36f)
                close()
            }
        }.build()
        return _StarOneQuarter28!!
    }

@Suppress("ObjectPropertyName")
private var _StarOneQuarter28: ImageVector? = null
