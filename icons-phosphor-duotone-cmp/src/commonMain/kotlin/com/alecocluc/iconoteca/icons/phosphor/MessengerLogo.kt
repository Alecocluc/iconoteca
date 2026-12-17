package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.MessengerLogo: ImageVector
    get() {
        if (_MessengerLogo != null) {
            return _MessengerLogo!!
        }
        _MessengerLogo = ImageVector.Builder(
            name = "MessengerLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 128f)
                arcTo(96f, 96f, 0f, false, true, 79.93f, 211.11f)
                horizontalLineToRelative(0f)
                lineTo(42.54f, 223.58f)
                arcToRelative(8f, 8f, 0f, false, true, -10.12f, -10.12f)
                lineToRelative(12.47f, -37.39f)
                horizontalLineToRelative(0f)
                arcTo(96f, 96f, 0f, true, true, 224f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(181.66f, 106.34f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 11.32f)
                lineToRelative(-32f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineTo(112f, 123.31f)
                lineTo(85.66f, 149.66f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineToRelative(32f, -32f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineTo(144f, 132.69f)
                lineToRelative(26.34f, -26.35f)
                arcTo(8f, 8f, 0f, false, true, 181.66f, 106.34f)
                close()
                moveTo(232f, 128f)
                arcTo(104f, 104f, 0f, false, true, 79.12f, 219.82f)
                lineTo(45.07f, 231.17f)
                arcToRelative(16f, 16f, 0f, false, true, -20.24f, -20.24f)
                lineToRelative(11.35f, -34.05f)
                arcTo(104f, 104f, 0f, true, true, 232f, 128f)
                close()
                moveToRelative(-16f, 0f)
                arcTo(88f, 88f, 0f, true, false, 51.81f, 172.06f)
                arcToRelative(8f, 8f, 0f, false, true, 0.66f, 6.54f)
                lineTo(40f, 216f)
                lineTo(77.4f, 203.52f)
                arcToRelative(8f, 8f, 0f, false, true, 6.54f, 0.67f)
                arcTo(88f, 88f, 0f, false, false, 216f, 128f)
                close()
            }
        }.build()
        return _MessengerLogo!!
    }

@Suppress("ObjectPropertyName")
private var _MessengerLogo: ImageVector? = null
