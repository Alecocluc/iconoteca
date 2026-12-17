package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Fingerprint: ImageVector
    get() {
        if (_Fingerprint != null) {
            return _Fingerprint!!
        }
        _Fingerprint = ImageVector.Builder(
            name = "Fingerprint",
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
                moveTo(72f, 128f)
                arcToRelative(134.63f, 134.63f, 0f, false, true, -14.16f, 60.47f)
                arcToRelative(8f, 8f, 0f, true, true, -14.32f, -7.12f)
                arcTo(118.8f, 118.8f, 0f, false, false, 56f, 128f)
                arcTo(71.73f, 71.73f, 0f, false, true, 83f, 71.8f)
                arcTo(8f, 8f, 0f, true, true, 93f, 84.29f)
                arcTo(55.76f, 55.76f, 0f, false, false, 72f, 128f)
                close()
                moveToRelative(56f, -8f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                arcToRelative(184.12f, 184.12f, 0f, false, true, -23f, 89.1f)
                arcToRelative(8f, 8f, 0f, false, false, 14f, 7.76f)
                arcTo(200.19f, 200.19f, 0f, false, false, 136f, 128f)
                arcTo(8f, 8f, 0f, false, false, 128f, 120f)
                close()
                moveToRelative(0f, -32f)
                arcToRelative(40f, 40f, 0f, false, false, -40f, 40f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                arcToRelative(24f, 24f, 0f, false, true, 48f, 0f)
                arcToRelative(214.09f, 214.09f, 0f, false, true, -20.51f, 92f)
                arcTo(8f, 8f, 0f, true, false, 146f, 226.83f)
                arcTo(230f, 230f, 0f, false, false, 168f, 128f)
                arcTo(40f, 40f, 0f, false, false, 128f, 88f)
                close()
                moveToRelative(0f, -64f)
                arcTo(104.11f, 104.11f, 0f, false, false, 24f, 128f)
                arcToRelative(87.76f, 87.76f, 0f, false, true, -5f, 29.33f)
                arcToRelative(8f, 8f, 0f, false, false, 15.09f, 5.33f)
                arcTo(103.9f, 103.9f, 0f, false, false, 40f, 128f)
                arcToRelative(88f, 88f, 0f, false, true, 176f, 0f)
                arcToRelative(282.24f, 282.24f, 0f, false, true, -5.29f, 54.45f)
                arcToRelative(8f, 8f, 0f, false, false, 6.3f, 9.4f)
                arcToRelative(8.22f, 8.22f, 0f, false, false, 1.55f, 0.15f)
                arcToRelative(8f, 8f, 0f, false, false, 7.84f, -6.45f)
                arcTo(298.37f, 298.37f, 0f, false, false, 232f, 128f)
                arcTo(104.12f, 104.12f, 0f, false, false, 128f, 24f)
                close()
                moveTo(94.4f, 152.17f)
                arcTo(8f, 8f, 0f, false, false, 85f, 158.42f)
                arcToRelative(151f, 151f, 0f, false, true, -17.21f, 45.44f)
                arcToRelative(8f, 8f, 0f, false, false, 13.86f, 8f)
                arcToRelative(166.67f, 166.67f, 0f, false, false, 19f, -50.25f)
                arcTo(8f, 8f, 0f, false, false, 94.4f, 152.17f)
                close()
                moveTo(128f, 56f)
                arcToRelative(72.85f, 72.85f, 0f, false, false, -9f, 0.56f)
                arcToRelative(8f, 8f, 0f, false, false, 2f, 15.87f)
                arcTo(56.08f, 56.08f, 0f, false, true, 184f, 128f)
                arcToRelative(252.12f, 252.12f, 0f, false, true, -1.92f, 31f)
                arcTo(8f, 8f, 0f, false, false, 189f, 168f)
                arcToRelative(8.39f, 8.39f, 0f, false, false, 1f, 0.06f)
                arcToRelative(8f, 8f, 0f, false, false, 7.92f, -7f)
                arcToRelative(266.48f, 266.48f, 0f, false, false, 2f, -33f)
                arcTo(72.08f, 72.08f, 0f, false, false, 128f, 56f)
                close()
                moveToRelative(57.93f, 128.25f)
                arcToRelative(8f, 8f, 0f, false, false, -9.75f, 5.75f)
                curveToRelative(-1.46f, 5.69f, -3.15f, 11.4f, -5f, 17f)
                arcToRelative(8f, 8f, 0f, false, false, 5f, 10.13f)
                arcToRelative(7.88f, 7.88f, 0f, false, false, 2.55f, 0.42f)
                arcToRelative(8f, 8f, 0f, false, false, 7.58f, -5.46f)
                curveToRelative(2f, -5.92f, 3.79f, -12f, 5.35f, -18.05f)
                arcTo(8f, 8f, 0f, false, false, 185.94f, 184.26f)
                close()
            }
        }.build()
        return _Fingerprint!!
    }

@Suppress("ObjectPropertyName")
private var _Fingerprint: ImageVector? = null
