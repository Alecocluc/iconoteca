package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FingerprintSimple: ImageVector
    get() {
        if (_FingerprintSimple != null) {
            return _FingerprintSimple!!
        }
        _FingerprintSimple = ImageVector.Builder(
            name = "FingerprintSimple",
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
                arcToRelative(96f, 96f, 0f, true, true, -96f, -96f)
                arcTo(96f, 96f, 0f, false, true, 224f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 128f)
                arcToRelative(246.64f, 246.64f, 0f, false, true, -18.54f, 94.24f)
                arcToRelative(8f, 8f, 0f, false, true, -7.4f, 5f)
                arcToRelative(8.19f, 8.19f, 0f, false, true, -3f, -0.6f)
                arcToRelative(8f, 8f, 0f, false, true, -4.36f, -10.45f)
                arcTo(230.67f, 230.67f, 0f, false, false, 168f, 128f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveTo(128f, 88f)
                arcToRelative(40.06f, 40.06f, 0f, false, true, 29.81f, 13.33f)
                arcToRelative(8f, 8f, 0f, true, false, 11.92f, -10.67f)
                arcTo(56f, 56f, 0f, false, false, 72f, 128f)
                arcToRelative(136.06f, 136.06f, 0f, false, true, -17f, 65.85f)
                arcToRelative(8f, 8f, 0f, true, false, 14f, 7.76f)
                arcTo(152.14f, 152.14f, 0f, false, false, 88f, 128f)
                arcTo(40f, 40f, 0f, false, true, 128f, 88f)
                close()
                moveToRelative(0f, -64f)
                arcToRelative(103.75f, 103.75f, 0f, false, false, -34.67f, 5.92f)
                arcTo(8f, 8f, 0f, false, false, 98.67f, 45f)
                arcTo(88.05f, 88.05f, 0f, false, true, 216f, 128f)
                arcToRelative(281.31f, 281.31f, 0f, false, true, -6.94f, 62.23f)
                arcToRelative(8f, 8f, 0f, false, false, 6f, 9.57f)
                arcToRelative(7.77f, 7.77f, 0f, false, false, 1.78f, 0.2f)
                arcToRelative(8f, 8f, 0f, false, false, 7.8f, -6.23f)
                arcTo(298.11f, 298.11f, 0f, false, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveTo(69.31f, 62.42f)
                arcTo(8f, 8f, 0f, true, false, 58.64f, 50.49f)
                arcTo(104.16f, 104.16f, 0f, false, false, 24f, 128f)
                arcToRelative(87.29f, 87.29f, 0f, false, true, -8f, 36.66f)
                arcToRelative(8f, 8f, 0f, false, false, 14.54f, 6.68f)
                arcTo(103.17f, 103.17f, 0f, false, false, 40f, 128f)
                arcTo(88.13f, 88.13f, 0f, false, true, 69.31f, 62.42f)
                close()
                moveToRelative(44.58f, 138.32f)
                arcToRelative(8f, 8f, 0f, false, false, -10.6f, 3.93f)
                curveToRelative(-1.93f, 4.2f, -4.05f, 8.39f, -6.3f, 12.44f)
                arcTo(8f, 8f, 0f, false, false, 100.11f, 228f)
                arcToRelative(7.88f, 7.88f, 0f, false, false, 3.87f, 1f)
                arcToRelative(8f, 8f, 0f, false, false, 7f, -4.12f)
                curveToRelative(2.44f, -4.41f, 4.74f, -9f, 6.84f, -13.52f)
                arcTo(8f, 8f, 0f, false, false, 113.89f, 200.74f)
                close()
                moveTo(128f, 120f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                arcToRelative(185.07f, 185.07f, 0f, false, true, -5.79f, 46f)
                arcToRelative(8f, 8f, 0f, false, false, 5.75f, 9.74f)
                arcToRelative(8.12f, 8.12f, 0f, false, false, 2f, 0.25f)
                arcToRelative(8f, 8f, 0f, false, false, 7.74f, -6f)
                arcToRelative(200.68f, 200.68f, 0f, false, false, 6.3f, -50f)
                arcTo(8f, 8f, 0f, false, false, 128f, 120f)
                close()
            }
        }.build()
        return _FingerprintSimple!!
    }

@Suppress("ObjectPropertyName")
private var _FingerprintSimple: ImageVector? = null
