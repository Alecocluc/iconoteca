package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.AirplaneLanding: ImageVector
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
                moveTo(252f, 216f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(240f)
                arcTo(12f, 12f, 0f, false, true, 252f, 216f)
                close()
                moveToRelative(-31.24f, -24.45f)
                lineTo(44.14f, 142.09f)
                arcTo(44.13f, 44.13f, 0f, false, true, 12f, 99.72f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, true, 38.32f, 29f)
                lineToRelative(5.48f, 1.83f)
                arcToRelative(12f, 12f, 0f, false, true, 7.49f, 7.3f)
                lineTo(61.2f, 65.59f)
                lineTo(84f, 72.09f)
                verticalLineTo(48f)
                arcToRelative(20f, 20f, 0f, false, true, 26.32f, -19f)
                lineToRelative(5.48f, 1.83f)
                arcToRelative(12f, 12f, 0f, false, true, 7.27f, 6.74f)
                lineToRelative(21.75f, 51.85f)
                lineToRelative(59f, 16.49f)
                arcTo(44.12f, 44.12f, 0f, false, true, 236f, 148.32f)
                verticalLineTo(180f)
                arcToRelative(12f, 12f, 0f, false, true, -15.24f, 11.55f)
                close()
                moveTo(212f, 148.32f)
                arcToRelative(20.05f, 20.05f, 0f, false, false, -14.65f, -19.27f)
                lineTo(132.77f, 111f)
                arcToRelative(12f, 12f, 0f, false, true, -7.84f, -6.91f)
                lineTo(108f, 63.71f)
                verticalLineTo(88f)
                arcTo(12f, 12f, 0f, false, true, 92.71f, 99.53f)
                lineTo(48.71f, 87f)
                arcToRelative(12f, 12f, 0f, false, true, -8f, -7.46f)
                lineTo(36f, 66.48f)
                verticalLineTo(99.72f)
                arcTo(20.07f, 20.07f, 0f, false, false, 50.61f, 119f)
                lineTo(212f, 164.18f)
                close()
            }
        }.build()
        return _AirplaneLanding!!
    }

@Suppress("ObjectPropertyName")
private var _AirplaneLanding: ImageVector? = null
