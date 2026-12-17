package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Radioactive: ImageVector
    get() {
        if (_Radioactive != null) {
            return _Radioactive!!
        }
        _Radioactive = ImageVector.Builder(
            name = "Radioactive",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(92f, 132f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, -8.81f, -3.91f)
                arcToRelative(12.2f, 12.2f, 0f, false, true, -3.14f, -9.31f)
                arcTo(99.82f, 99.82f, 0f, false, true, 70f, 46.2f)
                arcTo(12f, 12f, 0f, false, true, 87.29f, 50f)
                lineToRelative(25.94f, 45f)
                arcToRelative(4f, 4f, 0f, false, true, -6.92f, 4f)
                lineTo(80.36f, 54f)
                arcToRelative(4f, 4f, 0f, false, false, -5.78f, -1.27f)
                arcTo(91.83f, 91.83f, 0f, false, false, 36f, 119.5f)
                arcToRelative(4.2f, 4.2f, 0f, false, false, 1.08f, 3.2f)
                arcTo(3.9f, 3.9f, 0f, false, false, 40f, 124f)
                horizontalLineTo(92f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                close()
                moveToRelative(136f, -13.22f)
                arcTo(99.82f, 99.82f, 0f, false, false, 186f, 46.2f)
                arcTo(12f, 12f, 0f, false, false, 168.72f, 50f)
                lineTo(142.77f, 95f)
                arcToRelative(4f, 4f, 0f, false, false, 6.92f, 4f)
                lineTo(175.64f, 54f)
                arcToRelative(4f, 4f, 0f, false, true, 5.78f, -1.27f)
                arcTo(91.83f, 91.83f, 0f, false, true, 220f, 119.5f)
                arcToRelative(4.2f, 4.2f, 0f, false, true, -1.08f, 3.2f)
                arcTo(3.9f, 3.9f, 0f, false, true, 216f, 124f)
                horizontalLineTo(164f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(52f)
                arcToRelative(12f, 12f, 0f, false, false, 8.81f, -3.91f)
                arcTo(12.2f, 12.2f, 0f, false, false, 228f, 118.78f)
                close()
                moveToRelative(-78.48f, 38.4f)
                arcToRelative(4f, 4f, 0f, false, false, -6.93f, 4f)
                lineToRelative(25.82f, 44.73f)
                arcToRelative(4f, 4f, 0f, false, true, 0.35f, 3.22f)
                arcToRelative(3.9f, 3.9f, 0f, false, true, -2.12f, 2.41f)
                arcToRelative(92.24f, 92.24f, 0f, false, true, -77.18f, 0f)
                arcToRelative(3.9f, 3.9f, 0f, false, true, -2.12f, -2.41f)
                arcToRelative(4f, 4f, 0f, false, true, 0.35f, -3.22f)
                lineToRelative(25.82f, -44.73f)
                arcToRelative(4f, 4f, 0f, false, false, -6.93f, -4f)
                lineTo(80.71f, 201.91f)
                arcToRelative(12f, 12f, 0f, false, false, 5.34f, 16.89f)
                arcToRelative(100.24f, 100.24f, 0f, false, false, 83.9f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, 5.34f, -16.89f)
                close()
                moveTo(128f, 136f)
                arcToRelative(8f, 8f, 0f, true, false, -8f, -8f)
                arcTo(8f, 8f, 0f, false, false, 128f, 136f)
                close()
            }
        }.build()
        return _Radioactive!!
    }

@Suppress("ObjectPropertyName")
private var _Radioactive: ImageVector? = null
