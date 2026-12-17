package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Thermometer: ImageVector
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
                moveTo(212f, 52f)
                arcToRelative(32f, 32f, 0f, true, false, 32f, 32f)
                arcTo(32f, 32f, 0f, false, false, 212f, 52f)
                close()
                moveToRelative(0f, 40f)
                arcToRelative(8f, 8f, 0f, true, true, 8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 212f, 92f)
                close()
                moveTo(160f, 56f)
                arcTo(52f, 52f, 0f, false, false, 56f, 56f)
                verticalLineToRelative(94.69f)
                arcToRelative(64f, 64f, 0f, true, false, 104f, 0f)
                close()
                moveTo(108f, 228f)
                arcToRelative(40f, 40f, 0f, false, true, -30.91f, -65.39f)
                arcTo(12f, 12f, 0f, false, false, 80f, 154.78f)
                verticalLineTo(56f)
                arcToRelative(28f, 28f, 0f, false, true, 56f, 0f)
                verticalLineToRelative(98.77f)
                arcToRelative(12f, 12f, 0f, false, false, 2.77f, 7.68f)
                arcTo(40f, 40f, 0f, false, true, 108f, 228f)
                close()
                moveToRelative(24f, -40f)
                arcToRelative(24f, 24f, 0f, true, true, -36f, -20.78f)
                verticalLineTo(92f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(75.22f)
                arcTo(24f, 24f, 0f, false, true, 132f, 188f)
                close()
            }
        }.build()
        return _Thermometer!!
    }

@Suppress("ObjectPropertyName")
private var _Thermometer: ImageVector? = null
