package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ChargingStation: ImageVector
    get() {
        if (_ChargingStation != null) {
            return _ChargingStation!!
        }
        _ChargingStation = ImageVector.Builder(
            name = "ChargingStation",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(168f, 56f)
                verticalLineTo(216f)
                horizontalLineTo(56f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, true, 72f, 40f)
                horizontalLineToRelative(80f)
                arcTo(16f, 16f, 0f, false, true, 168f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(134.62f, 123.51f)
                arcToRelative(8f, 8f, 0f, false, true, 0.81f, 7.46f)
                lineToRelative(-16f, 40f)
                arcTo(8f, 8f, 0f, false, true, 104.57f, 165f)
                lineToRelative(11.61f, -29f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, -7.43f, -11f)
                lineToRelative(16f, -40f)
                arcTo(8f, 8f, 0f, true, true, 119.43f, 91f)
                lineToRelative(-11.61f, 29f)
                horizontalLineTo(128f)
                arcTo(8f, 8f, 0f, false, true, 134.62f, 123.51f)
                close()
                moveTo(248f, 86.63f)
                verticalLineTo(168f)
                arcToRelative(24f, 24f, 0f, false, true, -48f, 0f)
                verticalLineTo(128f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(176f)
                verticalLineToRelative(88f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(48f)
                verticalLineTo(56f)
                arcTo(24f, 24f, 0f, false, true, 72f, 32f)
                horizontalLineToRelative(80f)
                arcToRelative(24f, 24f, 0f, false, true, 24f, 24f)
                verticalLineToRelative(48f)
                horizontalLineToRelative(16f)
                arcToRelative(24f, 24f, 0f, false, true, 24f, 24f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(86.63f)
                arcTo(8f, 8f, 0f, false, false, 229.66f, 81f)
                lineTo(210.34f, 61.66f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(241f, 69.66f)
                arcTo(23.85f, 23.85f, 0f, false, true, 248f, 86.63f)
                close()
                moveTo(160f, 208f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(208f)
                close()
            }
        }.build()
        return _ChargingStation!!
    }

@Suppress("ObjectPropertyName")
private var _ChargingStation: ImageVector? = null
