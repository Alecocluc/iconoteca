package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.AirplaneInFlight: ImageVector
    get() {
        if (_AirplaneInFlight != null) {
            return _AirplaneInFlight!!
        }
        _AirplaneInFlight = ImageVector.Builder(
            name = "AirplaneInFlight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228f, 216f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(216f)
                arcTo(12f, 12f, 0f, false, true, 228f, 216f)
                close()
                moveToRelative(24f, -80f)
                verticalLineToRelative(24f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(61.07f)
                arcToRelative(43.72f, 43.72f, 0f, false, true, -42.14f, -31.36f)
                lineTo(4.86f, 93.75f)
                arcTo(20f, 20f, 0f, false, true, 24f, 68f)
                horizontalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, true, 8.48f, 3.51f)
                lineTo(61f, 92f)
                horizontalLineTo(76.27f)
                lineTo(69f, 70.32f)
                arcTo(20f, 20f, 0f, false, true, 88f, 44f)
                horizontalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, true, 8.48f, 3.51f)
                lineTo(149f, 92f)
                horizontalLineToRelative(59f)
                arcTo(44.05f, 44.05f, 0f, false, true, 252f, 136f)
                close()
                moveToRelative(-24f, 0f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(144f)
                arcToRelative(12f, 12f, 0f, false, true, -8.48f, -3.51f)
                lineTo(94.83f, 71.79f)
                lineToRelative(9.47f, 28.42f)
                arcTo(12f, 12f, 0f, false, true, 92.91f, 116f)
                horizontalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, true, -8.49f, -3.51f)
                lineTo(30.4f, 95.36f)
                lineToRelative(11.51f, 38.39f)
                arcTo(19.89f, 19.89f, 0f, false, false, 61.07f, 148f)
                horizontalLineTo(228f)
                close()
            }
        }.build()
        return _AirplaneInFlight!!
    }

@Suppress("ObjectPropertyName")
private var _AirplaneInFlight: ImageVector? = null
