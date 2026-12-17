package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Stop: ImageVector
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
                moveTo(200.73f, 42f)
                horizontalLineTo(55.27f)
                arcTo(13.28f, 13.28f, 0f, false, false, 42f, 55.27f)
                verticalLineTo(200.73f)
                arcTo(13.28f, 13.28f, 0f, false, false, 55.27f, 214f)
                horizontalLineTo(200.73f)
                arcTo(13.28f, 13.28f, 0f, false, false, 214f, 200.73f)
                verticalLineTo(55.27f)
                arcTo(13.28f, 13.28f, 0f, false, false, 200.73f, 42f)
                close()
                moveTo(202f, 200.73f)
                arcToRelative(1.27f, 1.27f, 0f, false, true, -1.27f, 1.27f)
                horizontalLineTo(55.27f)
                arcTo(1.27f, 1.27f, 0f, false, true, 54f, 200.73f)
                verticalLineTo(55.27f)
                arcTo(1.27f, 1.27f, 0f, false, true, 55.27f, 54f)
                horizontalLineTo(200.73f)
                arcTo(1.27f, 1.27f, 0f, false, true, 202f, 55.27f)
                close()
            }
        }.build()
        return _Stop!!
    }

@Suppress("ObjectPropertyName")
private var _Stop: ImageVector? = null
