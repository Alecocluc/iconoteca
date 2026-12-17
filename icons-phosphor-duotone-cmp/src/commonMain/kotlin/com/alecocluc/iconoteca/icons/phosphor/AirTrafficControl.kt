package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.AirTrafficControl: ImageVector
    get() {
        if (_AirTrafficControl != null) {
            return _AirTrafficControl!!
        }
        _AirTrafficControl = ImageVector.Builder(
            name = "AirTrafficControl",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(223.51f, 74.73f)
                lineToRelative(-26.18f, 72f)
                arcToRelative(8f, 8f, 0f, false, true, -7.52f, 5.27f)
                horizontalLineTo(66.19f)
                arcToRelative(8f, 8f, 0f, false, true, -7.52f, -5.27f)
                lineToRelative(-26.18f, -72f)
                arcTo(8f, 8f, 0f, false, true, 40f, 64f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 223.51f, 74.73f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(229.11f, 62.82f)
                arcTo(16f, 16f, 0f, false, false, 216f, 56f)
                horizontalLineTo(136f)
                verticalLineTo(24f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(16f)
                verticalLineTo(56f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 25f, 77.47f)
                lineToRelative(26.19f, 72f)
                arcToRelative(16f, 16f, 0f, false, false, 15f, 10.53f)
                horizontalLineTo(96f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(160f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(160f)
                horizontalLineToRelative(29.82f)
                arcToRelative(16f, 16f, 0f, false, false, 15f, -10.53f)
                lineToRelative(26.19f, -72f)
                arcTo(16f, 16f, 0f, false, false, 229.11f, 62.82f)
                close()
                moveTo(110.68f, 144f)
                lineTo(97.58f, 72f)
                horizontalLineToRelative(60.84f)
                lineToRelative(-13.1f, 72f)
                close()
                moveTo(40f, 72f)
                horizontalLineTo(81.32f)
                lineToRelative(13.09f, 72f)
                horizontalLineTo(66.18f)
                close()
                moveToRelative(149.82f, 72f)
                horizontalLineTo(161.59f)
                lineToRelative(13.09f, -72f)
                horizontalLineTo(216f)
                close()
            }
        }.build()
        return _AirTrafficControl!!
    }

@Suppress("ObjectPropertyName")
private var _AirTrafficControl: ImageVector? = null
