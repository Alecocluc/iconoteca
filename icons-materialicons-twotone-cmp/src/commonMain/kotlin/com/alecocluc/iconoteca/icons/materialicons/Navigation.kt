package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Navigation: ImageVector
    get() {
        if (_Navigation != null) {
            return _Navigation!!
        }
        _Navigation = ImageVector.Builder(
            name = "Navigation",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(7.72f, 17.7f)
                lineToRelative(3.47f, -1.53f)
                lineToRelative(0.81f, -0.36f)
                lineToRelative(0.81f, 0.36f)
                lineToRelative(3.47f, 1.53f)
                lineTo(12f, 7.27f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(4.5f, 20.29f)
                lineToRelative(0.71f, 0.71f)
                lineTo(12f, 18f)
                lineToRelative(6.79f, 3f)
                lineToRelative(0.71f, -0.71f)
                lineTo(12f, 2f)
                lineTo(4.5f, 20.29f)
                close()
                moveToRelative(8.31f, -4.12f)
                lineToRelative(-0.81f, -0.36f)
                lineToRelative(-0.81f, 0.36f)
                lineToRelative(-3.47f, 1.53f)
                lineTo(12f, 7.27f)
                lineToRelative(4.28f, 10.43f)
                lineToRelative(-3.47f, -1.53f)
                close()
            }
        }.build()
        return _Navigation!!
    }

@Suppress("ObjectPropertyName")
private var _Navigation: ImageVector? = null
