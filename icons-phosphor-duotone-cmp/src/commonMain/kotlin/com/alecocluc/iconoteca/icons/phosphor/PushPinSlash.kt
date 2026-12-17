package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.PushPinSlash: ImageVector
    get() {
        if (_PushPinSlash != null) {
            return _PushPinSlash!!
        }
        _PushPinSlash = ImageVector.Builder(
            name = "PushPinSlash",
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
                moveTo(53.92f, 34.62f)
                arcTo(8f, 8f, 0f, true, false, 42.08f, 45.38f)
                lineTo(67.37f, 73.2f)
                arcTo(69.82f, 69.82f, 0f, false, false, 38f, 87.63f)
                arcToRelative(16f, 16f, 0f, false, false, -1.29f, 23.78f)
                lineTo(85f, 159.71f)
                lineTo(42.34f, 202.34f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineTo(96.29f, 171f)
                lineToRelative(48.29f, 48.29f)
                arcTo(16f, 16f, 0f, false, false, 155.9f, 224f)
                curveToRelative(0.38f, 0f, 0.75f, 0f, 1.13f, 0f)
                arcToRelative(15.93f, 15.93f, 0f, false, false, 11.64f, -6.33f)
                arcToRelative(89.75f, 89.75f, 0f, false, false, 11.58f, -20.27f)
                lineToRelative(21.84f, 24f)
                arcToRelative(8f, 8f, 0f, true, false, 11.84f, -10.76f)
                close()
                moveTo(155.9f, 208f)
                lineTo(48f, 100.08f)
                curveTo(58.23f, 91.83f, 69.2f, 87.72f, 80.66f, 87.81f)
                lineToRelative(87.16f, 95.88f)
                curveTo(165.59f, 193.56f, 160.24f, 202.23f, 155.9f, 208f)
                close()
                moveToRelative(79.42f, -104f)
                lineToRelative(-44.64f, 44.79f)
                arcToRelative(8f, 8f, 0f, true, true, -11.33f, -11.3f)
                lineTo(224f, 92.7f)
                lineTo(163.32f, 32f)
                lineTo(122.1f, 73.35f)
                arcToRelative(8f, 8f, 0f, false, true, -11.33f, -11.29f)
                lineTo(152f, 20.7f)
                arcToRelative(16f, 16f, 0f, false, true, 22.63f, 0f)
                lineToRelative(60.69f, 60.68f)
                arcTo(16f, 16f, 0f, false, true, 235.32f, 104f)
                close()
            }
        }.build()
        return _PushPinSlash!!
    }

@Suppress("ObjectPropertyName")
private var _PushPinSlash: ImageVector? = null
