package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Thermometer: ImageVector
    get() {
        if (_Thermometer != null) {
            return _Thermometer!!
        }
        _Thermometer = ImageVector.Builder(
            name = "Thermometer",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212f, 56f)
                arcToRelative(28f, 28f, 0f, true, false, 28f, 28f)
                arcTo(28f, 28f, 0f, false, false, 212f, 56f)
                close()
                moveToRelative(0f, 40f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 212f, 96f)
                close()
                moveToRelative(-60f, 50.08f)
                verticalLineTo(40f)
                arcToRelative(32f, 32f, 0f, false, false, -64f, 0f)
                verticalLineTo(146.08f)
                arcToRelative(56f, 56f, 0f, true, false, 64f, 0f)
                close()
                moveTo(136f, 80f)
                horizontalLineTo(104f)
                verticalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                close()
            }
        }.build()
        return _Thermometer!!
    }

@Suppress("ObjectPropertyName")
private var _Thermometer: ImageVector? = null
