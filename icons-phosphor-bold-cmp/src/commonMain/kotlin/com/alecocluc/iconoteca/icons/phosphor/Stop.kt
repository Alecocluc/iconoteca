package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Stop: ImageVector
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
                moveTo(200.73f, 36f)
                horizontalLineTo(55.27f)
                arcTo(19.3f, 19.3f, 0f, false, false, 36f, 55.27f)
                verticalLineTo(200.73f)
                arcTo(19.3f, 19.3f, 0f, false, false, 55.27f, 220f)
                horizontalLineTo(200.73f)
                arcTo(19.3f, 19.3f, 0f, false, false, 220f, 200.73f)
                verticalLineTo(55.27f)
                arcTo(19.3f, 19.3f, 0f, false, false, 200.73f, 36f)
                close()
                moveTo(196f, 196f)
                horizontalLineTo(60f)
                verticalLineTo(60f)
                horizontalLineTo(196f)
                close()
            }
        }.build()
        return _Stop!!
    }

@Suppress("ObjectPropertyName")
private var _Stop: ImageVector? = null
