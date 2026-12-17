package com.alecocluc.iconoteca.icons.radix

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Radix.MaskOn: ImageVector
    get() {
        if (_MaskOn != null) {
            return _MaskOn!!
        }
        _MaskOn = ImageVector.Builder(
            name = "MaskOn",
            defaultWidth = 15.dp,
            defaultHeight = 15.dp,
            viewportWidth = 15f,
            viewportHeight = 15f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 1f)
                curveTo(14.5523f, 1f, 15f, 1.44772f, 15f, 2f)
                verticalLineTo(13f)
                curveTo(15f, 13.5523f, 14.5523f, 14f, 14f, 14f)
                horizontalLineTo(1f)
                curveTo(0.447715f, 14f, 2.01331e-08f, 13.5523f, 0f, 13f)
                verticalLineTo(2f)
                curveTo(0f, 1.44772f, 0.447715f, 1f, 1f, 1f)
                horizontalLineTo(14f)
                close()
                moveTo(7.5f, 4.375f)
                curveTo(5.77411f, 4.375f, 4.375f, 5.77411f, 4.375f, 7.5f)
                curveTo(4.375f, 9.22589f, 5.77411f, 10.625f, 7.5f, 10.625f)
                curveTo(9.22589f, 10.625f, 10.625f, 9.22589f, 10.625f, 7.5f)
                curveTo(10.625f, 5.77411f, 9.22589f, 4.375f, 7.5f, 4.375f)
                close()
            }
        }.build()
        return _MaskOn!!
    }

@Suppress("ObjectPropertyName")
private var _MaskOn: ImageVector? = null
