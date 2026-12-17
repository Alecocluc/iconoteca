package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.AirplaneLanding: ImageVector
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
            ) {
                moveTo(248f, 216f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(240f)
                arcTo(8f, 8f, 0f, false, true, 248f, 216f)
                close()
                moveToRelative(-24f, -24f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(148.32f)
                arcToRelative(40.13f, 40.13f, 0f, false, false, -29.28f, -38.54f)
                lineToRelative(-60.84f, -17f)
                lineToRelative(-22.5f, -53.63f)
                arcToRelative(8f, 8f, 0f, false, false, -4.85f, -4.5f)
                lineToRelative(-5.47f, -1.82f)
                arcTo(16f, 16f, 0f, false, false, 88f, 48f)
                verticalLineTo(77.39f)
                lineTo(58.13f, 68.88f)
                lineTo(47.52f, 39.51f)
                arcToRelative(8f, 8f, 0f, false, false, -5f, -4.87f)
                lineToRelative(-5.47f, -1.82f)
                arcTo(16f, 16f, 0f, false, false, 16f, 48f)
                verticalLineToRelative(55.72f)
                arcToRelative(40.12f, 40.12f, 0f, false, false, 29.21f, 38.52f)
                lineTo(221.84f, 191.7f)
                arcTo(8f, 8f, 0f, false, false, 224f, 192f)
                close()
            }
        }.build()
        return _AirplaneLanding!!
    }

@Suppress("ObjectPropertyName")
private var _AirplaneLanding: ImageVector? = null
