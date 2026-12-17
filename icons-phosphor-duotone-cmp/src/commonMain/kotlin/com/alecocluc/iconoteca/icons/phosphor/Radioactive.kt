package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Radioactive: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(92f, 128f)
                horizontalLineTo(40f)
                arcToRelative(8.1f, 8.1f, 0f, false, true, -8f, -8.86f)
                arcTo(95.94f, 95.94f, 0f, false, true, 72.27f, 49.47f)
                arcTo(8f, 8f, 0f, false, true, 83.82f, 52f)
                lineToRelative(26f, 44.94f)
                arcTo(36f, 36f, 0f, false, false, 92f, 128f)
                close()
                moveToRelative(54f, 31.18f)
                arcToRelative(36f, 36f, 0f, false, true, -36f, 0f)
                lineTo(84.17f, 203.91f)
                arcToRelative(8f, 8f, 0f, false, false, 3.56f, 11.26f)
                arcToRelative(96.24f, 96.24f, 0f, false, false, 80.54f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 3.56f, -11.26f)
                close()
                moveToRelative(78f, -40f)
                arcToRelative(95.94f, 95.94f, 0f, false, false, -40.24f, -69.67f)
                arcTo(8f, 8f, 0f, false, false, 172.18f, 52f)
                lineTo(146.23f, 97f)
                arcTo(36f, 36f, 0f, false, true, 164f, 126.12f)
                curveToRelative(0f, 0.62f, 0.05f, 1.23f, 0.05f, 1.85f)
                lineToRelative(52f, 0f)
                arcTo(8.1f, 8.1f, 0f, false, false, 224f, 119.14f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(116f, 128f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 116f, 128f)
                close()
                moveToRelative(-16f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                lineToRelative(-51.93f, 0f)
                arcToRelative(0.19f, 0.19f, 0f, false, true, -0.07f, -0.16f)
                arcTo(87.83f, 87.83f, 0f, false, true, 76.89f, 56f)
                lineToRelative(26f, 45f)
                arcToRelative(8f, 8f, 0f, true, false, 13.86f, -8f)
                lineTo(90.75f, 48f)
                arcToRelative(16f, 16f, 0f, false, false, -23.1f, -5.07f)
                arcToRelative(103.83f, 103.83f, 0f, false, false, -43.58f, 75.49f)
                arcToRelative(16.21f, 16.21f, 0f, false, false, 4.17f, 12.37f)
                arcTo(16f, 16f, 0f, false, false, 40f, 136f)
                horizontalLineTo(92f)
                arcTo(8f, 8f, 0f, false, false, 100f, 128f)
                close()
                moveToRelative(131.93f, -9.58f)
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
            }
        }.build()
        return _Radioactive!!
    }

@Suppress("ObjectPropertyName")
private var _Radioactive: ImageVector? = null
