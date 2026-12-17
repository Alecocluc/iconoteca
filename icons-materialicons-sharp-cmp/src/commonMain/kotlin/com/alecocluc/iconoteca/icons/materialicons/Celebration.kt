package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Celebration: ImageVector
    get() {
        if (_Celebration != null) {
            return _Celebration!!
        }
        _Celebration = ImageVector.Builder(
            name = "Celebration",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(2f, 22f)
                lineToRelative(14f, -5f)
                lineToRelative(-9f, -9f)
                close()
                moveToRelative(12.53f, -9.47f)
                lineTo(21f, 6.05f)
                lineToRelative(1.48f, 1.48f)
                lineToRelative(1.06f, -1.06f)
                lineTo(21f, 3.93f)
                lineToRelative(-7.53f, 7.53f)
                lineToRelative(1.06f, 1.07f)
                close()
                moveTo(10.94f, 6f)
                lineTo(9.47f, 7.47f)
                lineToRelative(1.06f, 1.06f)
                lineToRelative(2.54f, -2.54f)
                lineToRelative(-2.54f, -2.53f)
                lineToRelative(-1.06f, 1.07f)
                lineTo(10.94f, 6f)
                close()
                moveToRelative(8.03f, 3.97f)
                lineToRelative(-3.5f, 3.5f)
                lineToRelative(1.06f, 1.06f)
                lineTo(19f, 12.06f)
                lineToRelative(2.5f, 2.49f)
                lineToRelative(1.06f, -1.06f)
                lineToRelative(-3.59f, -3.52f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15.97f, 4.97f)
                lineToRelative(-4.5f, 4.5f)
                lineToRelative(1.06f, 1.06f)
                lineTo(18.07f, 5f)
                lineToRelative(-3.53f, -3.53f)
                lineToRelative(-1.06f, 1.06f)
                lineToRelative(2.49f, 2.44f)
                close()
            }
        }.build()
        return _Celebration!!
    }

@Suppress("ObjectPropertyName")
private var _Celebration: ImageVector? = null
