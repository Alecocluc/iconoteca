package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.AirplaneTakeoff: ImageVector
    get() {
        if (_AirplaneTakeoff != null) {
            return _AirplaneTakeoff!!
        }
        _AirplaneTakeoff = ImageVector.Builder(
            name = "AirplaneTakeoff",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(172f, 216f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(168f)
                arcTo(4f, 4f, 0f, false, true, 172f, 216f)
                close()
                moveTo(243.93f, 92.41f)
                arcToRelative(4f, 4f, 0f, false, true, -1.88f, 2.7f)
                lineToRelative(-147.41f, 88f)
                arcToRelative(36.15f, 36.15f, 0f, false, true, -18.2f, 4.95f)
                arcToRelative(35.78f, 35.78f, 0f, false, true, -24.55f, -9.79f)
                lineTo(15.73f, 142.89f)
                arcToRelative(12f, 12f, 0f, false, true, 3.44f, -19.68f)
                lineToRelative(3.07f, -1.5f)
                arcToRelative(4f, 4f, 0f, false, true, 3f, -0.2f)
                lineToRelative(30f, 10.13f)
                lineTo(81.5f, 115.8f)
                lineTo(55.91f, 91f)
                arcToRelative(12f, 12f, 0f, false, true, 3.36f, -19.89f)
                lineToRelative(0.16f, -0.06f)
                lineToRelative(7.15f, -2.71f)
                arcToRelative(4f, 4f, 0f, false, true, 2.8f, 0f)
                lineTo(125.11f, 88.8f)
                lineTo(178.32f, 57f)
                arcToRelative(35.83f, 35.83f, 0f, false, true, 46.14f, 8.22f)
                lineToRelative(18.69f, 24f)
                arcTo(4f, 4f, 0f, false, true, 243.93f, 92.41f)
                close()
                moveToRelative(-9.87f, -1.85f)
                lineTo(218.21f, 70.24f)
                arcToRelative(27.85f, 27.85f, 0f, false, false, -35.81f, -6.33f)
                lineTo(127.58f, 96.64f)
                arcToRelative(4f, 4f, 0f, false, true, -3.44f, 0.32f)
                lineTo(68f, 76.31f)
                lineToRelative(-5.66f, 2.14f)
                arcToRelative(4f, 4f, 0f, false, false, -1f, 6.62f)
                arcToRelative(1.14f, 1.14f, 0f, false, false, 0.11f, 0.11f)
                lineToRelative(29.35f, 28.49f)
                arcToRelative(4f, 4f, 0f, false, true, -0.72f, 6.29f)
                lineTo(57.86f, 139.44f)
                arcToRelative(4f, 4f, 0f, false, true, -3.35f, 0.37f)
                lineToRelative(-30.23f, -10.2f)
                lineToRelative(-1.67f, 0.82f)
                lineToRelative(-0.18f, 0.09f)
                arcToRelative(4f, 4f, 0f, false, false, -1.16f, 6.59f)
                lineTo(57.42f, 172.5f)
                arcToRelative(27.82f, 27.82f, 0f, false, false, 33.16f, 3.72f)
                close()
            }
        }.build()
        return _AirplaneTakeoff!!
    }

@Suppress("ObjectPropertyName")
private var _AirplaneTakeoff: ImageVector? = null
