package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.AirplaneLanding: ImageVector
    get() {
        if (_AirplaneLanding != null) {
            return _AirplaneLanding!!
        }
        _AirplaneLanding = ImageVector.Builder(
            name = "AirplaneLanding",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 148.32f)
                verticalLineTo(184f)
                lineTo(47.37f, 134.54f)
                arcTo(32f, 32f, 0f, false, true, 24f, 103.73f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 10.53f, -7.59f)
                lineTo(40f, 42.24f)
                lineTo(52f, 75.46f)
                lineTo(96f, 88f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 10.53f, -7.59f)
                lineTo(112f, 42.24f)
                lineToRelative(24f, 57.2f)
                lineToRelative(64.56f, 18f)
                arcTo(32f, 32f, 0f, false, true, 224f, 148.32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248f, 216f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(240f)
                arcTo(8f, 8f, 0f, false, true, 248f, 216f)
                close()
                moveToRelative(-26.16f, -24.3f)
                lineTo(45.21f, 142.24f)
                arcTo(40.12f, 40.12f, 0f, false, true, 16f, 103.72f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, true, 37.06f, 32.82f)
                lineToRelative(5.47f, 1.82f)
                arcToRelative(8f, 8f, 0f, false, true, 5f, 4.87f)
                lineTo(58.13f, 68.88f)
                lineTo(88f, 77.39f)
                verticalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, 21.06f, -15.18f)
                lineToRelative(5.47f, 1.82f)
                arcToRelative(8f, 8f, 0f, false, true, 4.85f, 4.5f)
                lineToRelative(22.5f, 53.63f)
                lineToRelative(60.84f, 17f)
                arcTo(40.13f, 40.13f, 0f, false, true, 232f, 148.32f)
                verticalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, true, -10.16f, 7.7f)
                close()
                moveTo(216f, 148.32f)
                arcToRelative(24.09f, 24.09f, 0f, false, false, -17.58f, -23.13f)
                lineToRelative(-64.57f, -18f)
                arcToRelative(8f, 8f, 0f, false, true, -5.23f, -4.61f)
                lineTo(106f, 48.67f)
                lineTo(104f, 48f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, -10.19f, 7.7f)
                lineToRelative(-44f, -12.54f)
                arcToRelative(8f, 8f, 0f, false, true, -5.33f, -5f)
                lineTo(33.79f, 48.59f)
                lineTo(32f, 48f)
                verticalLineToRelative(55.72f)
                arcToRelative(24.09f, 24.09f, 0f, false, false, 17.53f, 23.12f)
                lineTo(216f, 173.45f)
                close()
            }
        }.build()
        return _AirplaneLanding!!
    }

@Suppress("ObjectPropertyName")
private var _AirplaneLanding: ImageVector? = null
