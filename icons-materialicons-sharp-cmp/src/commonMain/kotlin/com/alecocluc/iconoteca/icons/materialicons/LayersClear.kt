package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.LayersClear: ImageVector
    get() {
        if (_LayersClear != null) {
            return _LayersClear!!
        }
        _LayersClear = ImageVector.Builder(
            name = "LayersClear",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21f, 9f)
                lineToRelative(-9f, -7f)
                lineToRelative(-2.59f, 2.02f)
                lineToRelative(7.87f, 7.87f)
                close()
                moveToRelative(0f, 5.07f)
                lineToRelative(-1.63f, -1.27f)
                lineToRelative(-0.67f, 0.52f)
                lineToRelative(1.43f, 1.43f)
                close()
                moveTo(3.41f, 0.86f)
                lineTo(2f, 2.27f)
                lineToRelative(4.22f, 4.22f)
                lineTo(3f, 9f)
                lineToRelative(9f, 7f)
                lineToRelative(2.1f, -1.63f)
                lineToRelative(1.42f, 1.42f)
                lineToRelative(-3.53f, 2.75f)
                lineToRelative(-7.37f, -5.73f)
                lineTo(3f, 14.07f)
                lineToRelative(9f, 7f)
                lineToRelative(4.95f, -3.85f)
                lineTo(20.73f, 21f)
                lineToRelative(1.41f, -1.41f)
                close()
            }
        }.build()
        return _LayersClear!!
    }

@Suppress("ObjectPropertyName")
private var _LayersClear: ImageVector? = null
