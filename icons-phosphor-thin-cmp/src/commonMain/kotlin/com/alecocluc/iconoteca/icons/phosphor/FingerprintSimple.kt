package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FingerprintSimple: ImageVector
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
            ) {
                moveTo(180f, 128f)
                arcToRelative(242.63f, 242.63f, 0f, false, true, -18.23f, 92.72f)
                arcToRelative(4f, 4f, 0f, false, true, -7.4f, -3f)
                arcTo(234.75f, 234.75f, 0f, false, false, 172f, 128f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveTo(160.79f, 98.67f)
                arcToRelative(4f, 4f, 0f, false, false, 6f, -5.33f)
                arcTo(52f, 52f, 0f, false, false, 76f, 128f)
                arcTo(140f, 140f, 0f, false, true, 58.52f, 195.8f)
                arcToRelative(4f, 4f, 0f, false, false, 7f, 3.88f)
                arcTo(148.13f, 148.13f, 0f, false, false, 84f, 128f)
                arcToRelative(44f, 44f, 0f, false, true, 76.79f, -29.34f)
                close()
                moveTo(128f, 28f)
                arcToRelative(99.9f, 99.9f, 0f, false, false, -33.33f, 5.69f)
                arcToRelative(4f, 4f, 0f, true, false, 2.66f, 7.54f)
                arcTo(92.08f, 92.08f, 0f, false, true, 220f, 128f)
                arcToRelative(285.69f, 285.69f, 0f, false, true, -7f, 63.12f)
                arcToRelative(4f, 4f, 0f, false, false, 3f, 4.78f)
                arcToRelative(3.86f, 3.86f, 0f, false, false, 0.89f, 0.1f)
                arcToRelative(4f, 4f, 0f, false, false, 3.89f, -3.12f)
                arcTo(293f, 293f, 0f, false, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveTo(66.67f, 59.43f)
                arcToRelative(4f, 4f, 0f, false, false, -5.34f, -6f)
                arcTo(100.17f, 100.17f, 0f, false, false, 28f, 128f)
                arcToRelative(91.3f, 91.3f, 0f, false, true, -8.34f, 38.33f)
                arcToRelative(4f, 4f, 0f, false, false, 2f, 5.3f)
                arcToRelative(3.93f, 3.93f, 0f, false, false, 1.66f, 0.37f)
                arcToRelative(4f, 4f, 0f, false, false, 3.64f, -2.33f)
                arcTo(99.15f, 99.15f, 0f, false, false, 36f, 128f)
                arcTo(92.16f, 92.16f, 0f, false, true, 66.67f, 59.43f)
                close()
                moveToRelative(45.58f, 144.94f)
                arcToRelative(4f, 4f, 0f, false, false, -5.31f, 2f)
                curveToRelative(-2f, 4.29f, -4.13f, 8.57f, -6.42f, 12.71f)
                arcToRelative(4f, 4f, 0f, true, false, 7f, 3.88f)
                curveToRelative(2.39f, -4.32f, 4.65f, -8.78f, 6.7f, -13.25f)
                arcTo(4f, 4f, 0f, false, false, 112.25f, 204.37f)
                close()
                moveTo(128f, 124f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                arcToRelative(188.67f, 188.67f, 0f, false, true, -5.92f, 47f)
                arcToRelative(4f, 4f, 0f, false, false, 2.87f, 4.87f)
                arcToRelative(3.87f, 3.87f, 0f, false, false, 1f, 0.13f)
                arcToRelative(4f, 4f, 0f, false, false, 3.87f, -3f)
                arcTo(196.62f, 196.62f, 0f, false, false, 132f, 128f)
                arcTo(4f, 4f, 0f, false, false, 128f, 124f)
                close()
            }
        }.build()
        return _FingerprintSimple!!
    }

@Suppress("ObjectPropertyName")
private var _FingerprintSimple: ImageVector? = null
