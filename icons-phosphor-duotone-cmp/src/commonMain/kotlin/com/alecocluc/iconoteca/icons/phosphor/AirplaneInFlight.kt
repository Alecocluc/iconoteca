package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.AirplaneInFlight: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 136f)
                verticalLineToRelative(24f)
                horizontalLineTo(61.06f)
                arcToRelative(32f, 32f, 0f, false, true, -30.65f, -22.8f)
                lineTo(16.34f, 90.3f)
                arcTo(8f, 8f, 0f, false, true, 24f, 80f)
                horizontalLineToRelative(8f)
                lineToRelative(24f, 24f)
                horizontalLineTo(92.91f)
                lineTo(80.42f, 66.53f)
                arcTo(8f, 8f, 0f, false, true, 88f, 56f)
                horizontalLineToRelative(8f)
                lineToRelative(48f, 48f)
                horizontalLineToRelative(64f)
                arcTo(32f, 32f, 0f, false, true, 240f, 136f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 216f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, true, true, 0f, -16f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 216f)
                close()
                moveToRelative(24f, -80f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(61.07f)
                arcToRelative(39.75f, 39.75f, 0f, false, true, -38.31f, -28.51f)
                lineTo(8.69f, 92.6f)
                arcTo(16f, 16f, 0f, false, true, 24f, 72f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, true, 5.65f, 2.34f)
                lineTo(59.32f, 96f)
                horizontalLineTo(81.81f)
                lineToRelative(-9f, -26.94f)
                arcTo(16f, 16f, 0f, false, true, 88f, 48f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, true, 5.66f, 2.34f)
                lineTo(147.32f, 96f)
                horizontalLineTo(208f)
                arcTo(40f, 40f, 0f, false, true, 248f, 136f)
                close()
                moveToRelative(-16f, 0f)
                arcToRelative(24f, 24f, 0f, false, false, -24f, -24f)
                horizontalLineTo(144f)
                arcToRelative(8f, 8f, 0f, false, true, -5.65f, -2.34f)
                lineTo(92.69f, 64f)
                horizontalLineTo(88f)
                lineToRelative(12.49f, 37.47f)
                arcTo(8f, 8f, 0f, false, true, 92.91f, 112f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, -5.66f, -2.34f)
                lineTo(28.69f, 88f)
                horizontalLineTo(24f)
                lineToRelative(14.07f, 46.9f)
                arcToRelative(23.85f, 23.85f, 0f, false, false, 23f, 17.1f)
                horizontalLineTo(232f)
                close()
            }
        }.build()
        return _AirplaneInFlight!!
    }

@Suppress("ObjectPropertyName")
private var _AirplaneInFlight: ImageVector? = null
