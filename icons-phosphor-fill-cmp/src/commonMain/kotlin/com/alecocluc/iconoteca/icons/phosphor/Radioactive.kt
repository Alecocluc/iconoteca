package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Radioactive: ImageVector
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
                moveTo(116f, 128f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 116f, 128f)
                close()
                moveToRelative(-18.34f, 5.65f)
                arcTo(8f, 8f, 0f, false, false, 100f, 128f)
                arcToRelative(28.11f, 28.11f, 0f, false, true, 13.83f, -24.15f)
                arcTo(8f, 8f, 0f, false, false, 116.7f, 93f)
                lineTo(90.75f, 48f)
                arcToRelative(16f, 16f, 0f, false, false, -23.1f, -5.07f)
                arcToRelative(103.83f, 103.83f, 0f, false, false, -43.58f, 75.49f)
                arcToRelative(16.21f, 16.21f, 0f, false, false, 4.17f, 12.37f)
                arcTo(16f, 16f, 0f, false, false, 40f, 136f)
                horizontalLineTo(92f)
                arcTo(8f, 8f, 0f, false, false, 97.66f, 133.65f)
                close()
                moveToRelative(55.27f, 21.53f)
                arcTo(8f, 8f, 0f, false, false, 142f, 152.26f)
                arcToRelative(28.05f, 28.05f, 0f, false, true, -28f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, -10.93f, 2.93f)
                lineTo(77.25f, 199.91f)
                arcToRelative(16f, 16f, 0f, false, false, 7.12f, 22.52f)
                arcToRelative(104.24f, 104.24f, 0f, false, false, 87.26f, 0f)
                arcToRelative(16f, 16f, 0f, false, false, 7.12f, -22.52f)
                close()
                moveToRelative(79f, -36.76f)
                arcToRelative(103.83f, 103.83f, 0f, false, false, -43.58f, -75.49f)
                arcTo(16f, 16f, 0f, false, false, 165.25f, 48f)
                lineTo(139.3f, 93f)
                arcToRelative(8f, 8f, 0f, false, false, 2.87f, 10.9f)
                arcTo(28f, 28f, 0f, false, true, 156f, 126.54f)
                curveToRelative(0f, 0.48f, 0f, 1f, 0f, 1.44f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                lineToRelative(52f, 0f)
                arcToRelative(16f, 16f, 0f, false, false, 11.76f, -5.21f)
                arcTo(16.21f, 16.21f, 0f, false, false, 231.93f, 118.42f)
                close()
            }
        }.build()
        return _Radioactive!!
    }

@Suppress("ObjectPropertyName")
private var _Radioactive: ImageVector? = null
