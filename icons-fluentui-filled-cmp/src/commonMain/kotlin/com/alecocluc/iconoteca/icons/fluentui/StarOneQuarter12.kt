package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StarOneQuarter12: ImageVector
    get() {
        if (_StarOneQuarter12 != null) {
            return _StarOneQuarter12!!
        }
        _StarOneQuarter12 = ImageVector.Builder(
            name = "StarOneQuarter12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 2.12f)
                lineTo(4.17f, 3.8f)
                lineToRelative(-2.48f, 0.36f)
                arcToRelative(0.8f, 0.8f, 0f, false, false, -0.45f, 1.36f)
                lineToRelative(1.8f, 1.76f)
                lineToRelative(-0.42f, 2.47f)
                arcToRelative(0.84f, 0.84f, 0f, false, false, 0f, 0.26f)
                arcToRelative(0.8f, 0.8f, 0f, false, false, 1.16f, 0.59f)
                lineTo(5f, 9.95f)
                verticalLineTo(2.12f)
                close()
            }
        }.build()
        return _StarOneQuarter12!!
    }

@Suppress("ObjectPropertyName")
private var _StarOneQuarter12: ImageVector? = null
