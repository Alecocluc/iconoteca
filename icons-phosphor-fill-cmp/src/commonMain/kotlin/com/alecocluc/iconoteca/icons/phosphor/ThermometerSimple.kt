package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ThermometerSimple: ImageVector
    get() {
        if (_ThermometerSimple != null) {
            return _ThermometerSimple!!
        }
        _ThermometerSimple = ImageVector.Builder(
            name = "ThermometerSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 146.08f)
                verticalLineTo(40f)
                arcToRelative(32f, 32f, 0f, false, false, -64f, 0f)
                verticalLineTo(146.08f)
                arcToRelative(56f, 56f, 0f, true, false, 64f, 0f)
                close()
                moveTo(128f, 24f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineTo(80f)
                horizontalLineTo(112f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, true, 128f, 24f)
                close()
            }
        }.build()
        return _ThermometerSimple!!
    }

@Suppress("ObjectPropertyName")
private var _ThermometerSimple: ImageVector? = null
