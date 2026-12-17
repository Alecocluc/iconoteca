package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.PushPin: ImageVector
    get() {
        if (_PushPin != null) {
            return _PushPin!!
        }
        _PushPin = ImageVector.Builder(
            name = "PushPin",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(229.66f, 98.34f)
                lineTo(172.39f, 155.8f)
                curveToRelative(11.46f, 22.93f, -1.72f, 45.86f, -10.11f, 57f)
                arcToRelative(8f, 8f, 0f, false, true, -12f, 0.83f)
                lineTo(42.34f, 105.76f)
                arcTo(8f, 8f, 0f, false, true, 43f, 93.85f)
                curveToRelative(29.65f, -23.92f, 57.4f, -10f, 57.4f, -10f)
                lineToRelative(57.27f, -57.46f)
                arcToRelative(8f, 8f, 0f, false, true, 11.31f, 0f)
                lineTo(229.66f, 87f)
                arcTo(8f, 8f, 0f, false, true, 229.66f, 98.34f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(235.32f, 81.37f)
                lineTo(174.63f, 20.69f)
                arcToRelative(16f, 16f, 0f, false, false, -22.63f, 0f)
                lineTo(98.37f, 74.49f)
                curveToRelative(-10.66f, -3.34f, -35f, -7.37f, -60.4f, 13.14f)
                arcToRelative(16f, 16f, 0f, false, false, -1.29f, 23.78f)
                lineTo(85f, 159.71f)
                lineTo(42.34f, 202.34f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineTo(96.29f, 171f)
                lineToRelative(48.29f, 48.29f)
                arcTo(16f, 16f, 0f, false, false, 155.9f, 224f)
                curveToRelative(0.38f, 0f, 0.75f, 0f, 1.13f, 0f)
                arcToRelative(15.93f, 15.93f, 0f, false, false, 11.64f, -6.33f)
                curveToRelative(19.64f, -26.1f, 17.75f, -47.32f, 13.19f, -60f)
                lineTo(235.33f, 104f)
                arcTo(16f, 16f, 0f, false, false, 235.32f, 81.37f)
                close()
                moveTo(224f, 92.69f)
                horizontalLineToRelative(0f)
                lineToRelative(-57.27f, 57.46f)
                arcToRelative(8f, 8f, 0f, false, false, -1.49f, 9.22f)
                curveToRelative(9.46f, 18.93f, -1.8f, 38.59f, -9.34f, 48.62f)
                lineTo(48f, 100.08f)
                curveToRelative(12.08f, -9.74f, 23.64f, -12.31f, 32.48f, -12.31f)
                arcTo(40.13f, 40.13f, 0f, false, true, 96.81f, 91f)
                arcToRelative(8f, 8f, 0f, false, false, 9.25f, -1.51f)
                lineTo(163.32f, 32f)
                lineTo(224f, 92.68f)
                close()
            }
        }.build()
        return _PushPin!!
    }

@Suppress("ObjectPropertyName")
private var _PushPin: ImageVector? = null
