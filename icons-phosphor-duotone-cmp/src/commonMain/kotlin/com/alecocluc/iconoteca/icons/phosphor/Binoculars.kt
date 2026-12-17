package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Binoculars: ImageVector
    get() {
        if (_Binoculars != null) {
            return _Binoculars!!
        }
        _Binoculars = ImageVector.Builder(
            name = "Binoculars",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(104f, 168f)
                arcToRelative(40f, 40f, 0f, true, true, -40f, -40f)
                arcTo(40f, 40f, 0f, false, true, 104f, 168f)
                close()
                moveToRelative(88f, -40f)
                arcToRelative(40f, 40f, 0f, true, false, 40f, 40f)
                arcTo(40f, 40f, 0f, false, false, 192f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(237.2f, 151.87f)
                verticalLineToRelative(0f)
                arcToRelative(47.1f, 47.1f, 0f, false, false, -2.35f, -5.45f)
                lineTo(193.26f, 51.8f)
                arcToRelative(7.82f, 7.82f, 0f, false, false, -1.66f, -2.44f)
                arcToRelative(32f, 32f, 0f, false, false, -45.26f, 0f)
                arcTo(8f, 8f, 0f, false, false, 144f, 55f)
                verticalLineTo(80f)
                horizontalLineTo(112f)
                verticalLineTo(55f)
                arcToRelative(8f, 8f, 0f, false, false, -2.34f, -5.66f)
                arcToRelative(32f, 32f, 0f, false, false, -45.26f, 0f)
                arcToRelative(7.82f, 7.82f, 0f, false, false, -1.66f, 2.44f)
                lineTo(21.15f, 146.4f)
                arcToRelative(47.1f, 47.1f, 0f, false, false, -2.35f, 5.45f)
                verticalLineToRelative(0f)
                arcTo(48f, 48f, 0f, true, false, 112f, 168f)
                verticalLineTo(96f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(72f)
                arcToRelative(48f, 48f, 0f, true, false, 93.2f, -16.13f)
                close()
                moveTo(76.71f, 59.75f)
                arcToRelative(16f, 16f, 0f, false, true, 19.29f, -1f)
                verticalLineToRelative(73.51f)
                arcToRelative(47.9f, 47.9f, 0f, false, false, -46.79f, -9.92f)
                close()
                moveTo(64f, 200f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 64f, 200f)
                close()
                moveTo(160f, 58.74f)
                arcToRelative(16f, 16f, 0f, false, true, 19.29f, 1f)
                lineToRelative(27.5f, 62.58f)
                arcTo(47.9f, 47.9f, 0f, false, false, 160f, 132.25f)
                close()
                moveTo(192f, 200f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 192f, 200f)
                close()
            }
        }.build()
        return _Binoculars!!
    }

@Suppress("ObjectPropertyName")
private var _Binoculars: ImageVector? = null
