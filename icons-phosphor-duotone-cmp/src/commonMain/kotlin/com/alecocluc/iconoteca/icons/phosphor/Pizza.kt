package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Pizza: ImageVector
    get() {
        if (_Pizza != null) {
            return _Pizza!!
        }
        _Pizza = ImageVector.Builder(
            name = "Pizza",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(218f, 91.76f)
                lineTo(187.13f, 142.4f)
                arcTo(32f, 32f, 0f, true, false, 154f, 196.78f)
                lineToRelative(-19.13f, 31.38f)
                arcToRelative(8f, 8f, 0f, false, true, -13.7f, 0f)
                lineTo(84.3f, 167.71f)
                arcToRelative(32f, 32f, 0f, true, false, -30.48f, -50f)
                lineTo(38f, 91.76f)
                arcToRelative(159.77f, 159.77f, 0f, false, true, 180f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(239.54f, 63f)
                arcToRelative(15.91f, 15.91f, 0f, false, false, -7.25f, -9.9f)
                arcToRelative(201.49f, 201.49f, 0f, false, false, -208.58f, 0f)
                arcToRelative(16f, 16f, 0f, false, false, -5.37f, 22f)
                lineToRelative(96f, 157.27f)
                arcToRelative(16f, 16f, 0f, false, false, 27.36f, 0f)
                lineTo(194f, 146.53f)
                verticalLineToRelative(0f)
                lineToRelative(43.61f, -71.45f)
                arcTo(15.82f, 15.82f, 0f, false, false, 239.54f, 63f)
                close()
                moveTo(63.59f, 118.5f)
                arcToRelative(24f, 24f, 0f, true, true, 24.47f, 40.09f)
                close()
                moveToRelative(87.92f, 66.95f)
                arcTo(24f, 24f, 0f, false, true, 176f, 145.37f)
                close()
                moveToRelative(32.93f, -53.93f)
                arcToRelative(40f, 40f, 0f, false, false, -41.38f, 67.77f)
                lineTo(128f, 224f)
                lineTo(96.5f, 172.43f)
                arcToRelative(40f, 40f, 0f, true, false, -41.35f, -67.76f)
                lineTo(48.8f, 94.26f)
                arcToRelative(152f, 152f, 0f, false, true, 158.39f, 0f)
                close()
                moveToRelative(31.1f, -50.93f)
                arcToRelative(168.12f, 168.12f, 0f, false, false, -175.08f, 0f)
                lineTo(32f, 66.77f)
                arcToRelative(185.6f, 185.6f, 0f, false, true, 192f, 0f)
                close()
            }
        }.build()
        return _Pizza!!
    }

@Suppress("ObjectPropertyName")
private var _Pizza: ImageVector? = null
