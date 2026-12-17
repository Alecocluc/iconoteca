package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Stop: ImageVector
    get() {
        if (_Stop != null) {
            return _Stop!!
        }
        _Stop = ImageVector.Builder(
            name = "Stop",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 55.27f)
                verticalLineTo(200.73f)
                arcTo(15.29f, 15.29f, 0f, false, true, 200.73f, 216f)
                horizontalLineTo(55.27f)
                arcTo(15.29f, 15.29f, 0f, false, true, 40f, 200.73f)
                verticalLineTo(55.27f)
                arcTo(15.29f, 15.29f, 0f, false, true, 55.27f, 40f)
                horizontalLineTo(200.73f)
                arcTo(15.29f, 15.29f, 0f, false, true, 216f, 55.27f)
                close()
            }
        }.build()
        return _Stop!!
    }

@Suppress("ObjectPropertyName")
private var _Stop: ImageVector? = null
