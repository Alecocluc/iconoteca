package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.NoSim: ImageVector
    get() {
        if (_NoSim != null) {
            return _NoSim!!
        }
        _NoSim = ImageVector.Builder(
            name = "NoSim",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.79f, 3.74f)
                lineTo(2.38f, 5.15f)
                lineToRelative(2.74f, 2.74f)
                lineToRelative(-0.12f, 0.12f)
                verticalLineTo(21f)
                horizontalLineToRelative(13.27f)
                lineToRelative(1.58f, 1.62f)
                lineToRelative(1.41f, -1.41f)
                close()
                moveTo(19f, 16.11f)
                verticalLineTo(3f)
                horizontalLineToRelative(-8.99f)
                lineTo(7.95f, 5.06f)
                close()
            }
        }.build()
        return _NoSim!!
    }

@Suppress("ObjectPropertyName")
private var _NoSim: ImageVector? = null
