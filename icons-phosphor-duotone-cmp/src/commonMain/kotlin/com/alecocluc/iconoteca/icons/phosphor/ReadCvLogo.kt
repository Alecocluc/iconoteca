package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ReadCvLogo: ImageVector
    get() {
        if (_ReadCvLogo != null) {
            return _ReadCvLogo!!
        }
        _ReadCvLogo = ImageVector.Builder(
            name = "ReadCvLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(215.88f, 56.39f)
                lineToRelative(-29.75f, 169f)
                arcToRelative(8f, 8f, 0f, false, true, -9.27f, 6.49f)
                lineToRelative(-130.25f, -23f)
                arcToRelative(8f, 8f, 0f, false, true, -6.49f, -9.26f)
                lineToRelative(29.75f, -169f)
                arcToRelative(8f, 8f, 0f, false, true, 9.27f, -6.49f)
                lineToRelative(130.25f, 23f)
                arcTo(8f, 8f, 0f, false, true, 215.88f, 56.39f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(210.78f, 39.25f)
                lineToRelative(-130.25f, -23f)
                arcTo(16f, 16f, 0f, false, false, 62f, 29.23f)
                lineToRelative(-29.75f, 169f)
                arcToRelative(16f, 16f, 0f, false, false, 13f, 18.53f)
                lineToRelative(130.25f, 23f)
                horizontalLineToRelative(0f)
                arcToRelative(16f, 16f, 0f, false, false, 18.54f, -13f)
                lineToRelative(29.75f, -169f)
                arcTo(16f, 16f, 0f, false, false, 210.78f, 39.25f)
                close()
                moveTo(178.26f, 224f)
                horizontalLineToRelative(0f)
                lineTo(48f, 201f)
                lineTo(77.75f, 32f)
                lineTo(208f, 55f)
                close()
                moveTo(89.34f, 58.42f)
                arcToRelative(8f, 8f, 0f, false, true, 9.27f, -6.48f)
                lineToRelative(83f, 14.65f)
                arcToRelative(8f, 8f, 0f, false, true, -1.39f, 15.88f)
                arcToRelative(8.36f, 8.36f, 0f, false, true, -1.4f, -0.12f)
                lineToRelative(-83f, -14.66f)
                arcTo(8f, 8f, 0f, false, true, 89.34f, 58.42f)
                close()
                moveTo(83.8f, 89.94f)
                arcToRelative(8f, 8f, 0f, false, true, 9.27f, -6.49f)
                lineToRelative(83f, 14.66f)
                arcTo(8f, 8f, 0f, false, true, 174.67f, 114f)
                arcToRelative(7.55f, 7.55f, 0f, false, true, -1.41f, -0.13f)
                lineToRelative(-83f, -14.65f)
                arcTo(8f, 8f, 0f, false, true, 83.8f, 89.94f)
                close()
                moveToRelative(-5.55f, 31.51f)
                arcTo(8f, 8f, 0f, false, true, 87.52f, 115f)
                lineTo(129f, 122.29f)
                arcToRelative(8f, 8f, 0f, false, true, -1.38f, 15.88f)
                arcToRelative(8.27f, 8.27f, 0f, false, true, -1.4f, -0.12f)
                lineToRelative(-41.5f, -7.33f)
                arcTo(8f, 8f, 0f, false, true, 78.25f, 121.45f)
                close()
            }
        }.build()
        return _ReadCvLogo!!
    }

@Suppress("ObjectPropertyName")
private var _ReadCvLogo: ImageVector? = null
