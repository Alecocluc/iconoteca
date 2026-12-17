package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.LayersClear: ImageVector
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
                moveToRelative(19.81f, 14.99f)
                lineToRelative(1.19f, -0.92f)
                lineToRelative(-1.43f, -1.43f)
                lineToRelative(-1.19f, 0.92f)
                lineToRelative(1.43f, 1.43f)
                close()
                moveToRelative(-0.45f, -4.72f)
                lineTo(21f, 9f)
                lineToRelative(-9f, -7f)
                lineToRelative(-2.91f, 2.27f)
                lineToRelative(7.87f, 7.88f)
                lineToRelative(2.4f, -1.88f)
                close()
                moveTo(3.27f, 1f)
                lineTo(2f, 2.27f)
                lineToRelative(4.22f, 4.22f)
                lineTo(3f, 9f)
                lineToRelative(1.63f, 1.27f)
                lineTo(12f, 16f)
                lineToRelative(2.1f, -1.63f)
                lineToRelative(1.43f, 1.43f)
                lineTo(12f, 18.54f)
                lineToRelative(-7.37f, -5.73f)
                lineTo(3f, 14.07f)
                lineToRelative(9f, 7f)
                lineToRelative(4.95f, -3.85f)
                lineTo(20.73f, 21f)
                lineTo(22f, 19.73f)
                lineTo(3.27f, 1f)
                close()
            }
        }.build()
        return _LayersClear!!
    }

@Suppress("ObjectPropertyName")
private var _LayersClear: ImageVector? = null
