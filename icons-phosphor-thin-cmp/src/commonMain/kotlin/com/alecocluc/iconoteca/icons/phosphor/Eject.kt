package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Eject: ImageVector
    get() {
        if (_Eject != null) {
            return _Eject!!
        }
        _Eject = ImageVector.Builder(
            name = "Eject",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 164f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(24f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(176f)
                arcTo(12f, 12f, 0f, false, false, 208f, 164f)
                close()
                moveToRelative(4f, 36f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveTo(48.23f, 140f)
                horizontalLineTo(207.77f)
                arcTo(12f, 12f, 0f, false, false, 219f, 132.67f)
                arcToRelative(11.68f, 11.68f, 0f, false, false, -2.33f, -12.8f)
                lineTo(143f, 42.37f)
                arcToRelative(20.75f, 20.75f, 0f, false, false, -29.92f, 0f)
                lineTo(39.3f, 119.87f)
                arcTo(11.68f, 11.68f, 0f, false, false, 37f, 132.67f)
                arcTo(12f, 12f, 0f, false, false, 48.23f, 140f)
                close()
                moveTo(45.1f, 125.39f)
                lineToRelative(73.73f, -77.51f)
                arcToRelative(12.78f, 12.78f, 0f, false, true, 18.34f, 0f)
                lineToRelative(73.73f, 77.51f)
                arcToRelative(3.66f, 3.66f, 0f, false, true, 0.77f, 4.12f)
                arcToRelative(4.1f, 4.1f, 0f, false, true, -3.9f, 2.49f)
                horizontalLineTo(48.23f)
                arcToRelative(4.1f, 4.1f, 0f, false, true, -3.9f, -2.49f)
                arcTo(3.66f, 3.66f, 0f, false, true, 45.1f, 125.39f)
                close()
            }
        }.build()
        return _Eject!!
    }

@Suppress("ObjectPropertyName")
private var _Eject: ImageVector? = null
