package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.Radioactive: ImageVector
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
                moveTo(92f, 136f)
                horizontalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, true, -11.76f, -5.21f)
                arcToRelative(16.21f, 16.21f, 0f, false, true, -4.17f, -12.37f)
                arcTo(103.83f, 103.83f, 0f, false, true, 67.65f, 42.93f)
                arcTo(16f, 16f, 0f, false, true, 90.75f, 48f)
                lineToRelative(26f, 45f)
                arcToRelative(8f, 8f, 0f, true, true, -13.86f, 8f)
                lineTo(76.89f, 56f)
                arcTo(87.83f, 87.83f, 0f, false, false, 40f, 119.86f)
                arcToRelative(0.19f, 0.19f, 0f, false, false, 0.07f, 0.16f)
                lineTo(92f, 120f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
                moveToRelative(139.93f, -17.58f)
                arcToRelative(103.83f, 103.83f, 0f, false, false, -43.58f, -75.49f)
                arcTo(16f, 16f, 0f, false, false, 165.25f, 48f)
                lineTo(139.3f, 93f)
                arcToRelative(8f, 8f, 0f, false, false, 13.86f, 8f)
                lineToRelative(26f, -45f)
                arcTo(87.87f, 87.87f, 0f, false, true, 216f, 119.86f)
                curveToRelative(0f, 0.07f, 0f, 0.12f, 0f, 0.14f)
                horizontalLineTo(164f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(52f)
                arcToRelative(16f, 16f, 0f, false, false, 11.76f, -5.21f)
                arcTo(16.21f, 16.21f, 0f, false, false, 231.93f, 118.42f)
                close()
                moveToRelative(-79f, 36.76f)
                arcToRelative(8f, 8f, 0f, true, false, -13.86f, 8f)
                lineToRelative(25.84f, 44.73f)
                arcToRelative(88.22f, 88.22f, 0f, false, true, -73.81f, 0f)
                lineToRelative(25.83f, -44.73f)
                arcToRelative(8f, 8f, 0f, true, false, -13.86f, -8f)
                lineTo(77.25f, 199.91f)
                arcToRelative(16f, 16f, 0f, false, false, 7.12f, 22.52f)
                arcToRelative(104.24f, 104.24f, 0f, false, false, 87.26f, 0f)
                arcToRelative(16f, 16f, 0f, false, false, 7.12f, -22.52f)
                close()
                moveTo(128f, 140f)
                arcToRelative(12f, 12f, 0f, true, false, -12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 128f, 140f)
                close()
            }
        }.build()
        return _Radioactive!!
    }

@Suppress("ObjectPropertyName")
private var _Radioactive: ImageVector? = null
