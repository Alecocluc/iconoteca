package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Stop: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 55.27f)
                verticalLineTo(200.73f)
                arcToRelative(7.28f, 7.28f, 0f, false, true, -7.27f, 7.27f)
                horizontalLineTo(55.27f)
                arcTo(7.28f, 7.28f, 0f, false, true, 48f, 200.73f)
                verticalLineTo(55.27f)
                arcTo(7.28f, 7.28f, 0f, false, true, 55.27f, 48f)
                horizontalLineTo(200.73f)
                arcTo(7.28f, 7.28f, 0f, false, true, 208f, 55.27f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200.73f, 40f)
                horizontalLineTo(55.27f)
                arcTo(15.29f, 15.29f, 0f, false, false, 40f, 55.27f)
                verticalLineTo(200.73f)
                arcTo(15.29f, 15.29f, 0f, false, false, 55.27f, 216f)
                horizontalLineTo(200.73f)
                arcTo(15.29f, 15.29f, 0f, false, false, 216f, 200.73f)
                verticalLineTo(55.27f)
                arcTo(15.29f, 15.29f, 0f, false, false, 200.73f, 40f)
                close()
                moveTo(200f, 200f)
                horizontalLineTo(56f)
                verticalLineTo(56f)
                horizontalLineTo(200f)
                close()
            }
        }.build()
        return _Stop!!
    }

@Suppress("ObjectPropertyName")
private var _Stop: ImageVector? = null
