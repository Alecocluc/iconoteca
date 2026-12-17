package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CloudRain: ImageVector
    get() {
        if (_CloudRain != null) {
            return _CloudRain!!
        }
        _CloudRain = ImageVector.Builder(
            name = "CloudRain",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 92f)
                arcToRelative(68f, 68f, 0f, false, true, -68f, 68f)
                horizontalLineTo(76f)
                arcTo(44f, 44f, 0f, true, true, 90.2f, 74.34f)
                verticalLineToRelative(0.11f)
                arcTo(68.06f, 68.06f, 0f, false, true, 224f, 92f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(158.66f, 196.44f)
                lineToRelative(-32f, 48f)
                arcToRelative(8f, 8f, 0f, true, true, -13.32f, -8.88f)
                lineToRelative(32f, -48f)
                arcToRelative(8f, 8f, 0f, false, true, 13.32f, 8.88f)
                close()
                moveTo(232f, 92f)
                arcToRelative(76.08f, 76.08f, 0f, false, true, -76f, 76f)
                horizontalLineTo(132.28f)
                lineToRelative(-29.62f, 44.44f)
                arcToRelative(8f, 8f, 0f, true, true, -13.32f, -8.88f)
                lineTo(113.05f, 168f)
                horizontalLineTo(76f)
                arcTo(52f, 52f, 0f, false, true, 76f, 64f)
                arcToRelative(53.26f, 53.26f, 0f, false, true, 8.92f, 0.76f)
                arcTo(76.08f, 76.08f, 0f, false, true, 232f, 92f)
                close()
                moveToRelative(-16f, 0f)
                arcTo(60.06f, 60.06f, 0f, false, false, 96f, 88.46f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, -0.92f)
                quadToRelative(0.21f, -3.66f, 0.77f, -7.23f)
                arcTo(38.11f, 38.11f, 0f, false, false, 76f, 80f)
                arcToRelative(36f, 36f, 0f, false, false, 0f, 72f)
                horizontalLineToRelative(80f)
                arcTo(60.07f, 60.07f, 0f, false, false, 216f, 92f)
                close()
            }
        }.build()
        return _CloudRain!!
    }

@Suppress("ObjectPropertyName")
private var _CloudRain: ImageVector? = null
