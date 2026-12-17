package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CloudSlash: ImageVector
    get() {
        if (_CloudSlash != null) {
            return _CloudSlash!!
        }
        _CloudSlash = ImageVector.Builder(
            name = "CloudSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 128f)
                arcToRelative(80f, 80f, 0f, false, true, -80f, 80f)
                horizontalLineTo(72f)
                arcTo(56f, 56f, 0f, true, true, 85.92f, 97.74f)
                lineToRelative(0f, 0.1f)
                arcTo(80f, 80f, 0f, false, true, 240f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(53.92f, 34.62f)
                arcTo(8f, 8f, 0f, true, false, 42.08f, 45.38f)
                lineTo(81.32f, 88.55f)
                lineToRelative(-0.06f, 0.12f)
                arcTo(65f, 65f, 0f, false, false, 72f, 88f)
                arcToRelative(64f, 64f, 0f, false, false, 0f, 128f)
                horizontalLineToRelative(88f)
                arcToRelative(87.34f, 87.34f, 0f, false, false, 31.8f, -5.93f)
                lineToRelative(10.28f, 11.31f)
                arcToRelative(8f, 8f, 0f, true, false, 11.84f, -10.76f)
                close()
                moveTo(160f, 200f)
                horizontalLineTo(72f)
                arcToRelative(48f, 48f, 0f, false, true, 0f, -96f)
                curveToRelative(1.1f, 0f, 2.2f, 0f, 3.3f, 0.12f)
                arcTo(88.4f, 88.4f, 0f, false, false, 72f, 128f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                arcToRelative(72.25f, 72.25f, 0f, false, true, 5.06f, -26.54f)
                lineToRelative(87f, 95.7f)
                arcTo(71.66f, 71.66f, 0f, false, true, 160f, 200f)
                close()
                moveToRelative(88f, -72f)
                arcToRelative(87.89f, 87.89f, 0f, false, true, -22.35f, 58.61f)
                arcTo(8f, 8f, 0f, false, true, 213.71f, 176f)
                arcTo(72f, 72f, 0f, false, false, 117.37f, 70f)
                arcToRelative(8f, 8f, 0f, false, true, -9.48f, -12.89f)
                arcTo(88f, 88f, 0f, false, true, 248f, 128f)
                close()
            }
        }.build()
        return _CloudSlash!!
    }

@Suppress("ObjectPropertyName")
private var _CloudSlash: ImageVector? = null
