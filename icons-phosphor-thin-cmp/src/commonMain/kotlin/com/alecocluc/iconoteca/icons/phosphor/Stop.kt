package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Stop: ImageVector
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
                moveTo(200.73f, 44f)
                horizontalLineTo(55.27f)
                arcTo(11.29f, 11.29f, 0f, false, false, 44f, 55.27f)
                verticalLineTo(200.73f)
                arcTo(11.29f, 11.29f, 0f, false, false, 55.27f, 212f)
                horizontalLineTo(200.73f)
                arcTo(11.29f, 11.29f, 0f, false, false, 212f, 200.73f)
                verticalLineTo(55.27f)
                arcTo(11.29f, 11.29f, 0f, false, false, 200.73f, 44f)
                close()
                moveTo(204f, 200.73f)
                arcToRelative(3.28f, 3.28f, 0f, false, true, -3.27f, 3.27f)
                horizontalLineTo(55.27f)
                arcTo(3.28f, 3.28f, 0f, false, true, 52f, 200.73f)
                verticalLineTo(55.27f)
                arcTo(3.28f, 3.28f, 0f, false, true, 55.27f, 52f)
                horizontalLineTo(200.73f)
                arcTo(3.28f, 3.28f, 0f, false, true, 204f, 55.27f)
                close()
            }
        }.build()
        return _Stop!!
    }

@Suppress("ObjectPropertyName")
private var _Stop: ImageVector? = null
