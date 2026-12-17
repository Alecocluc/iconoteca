package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Palette: ImageVector
    get() {
        if (_Palette != null) {
            return _Palette!!
        }
        _Palette = ImageVector.Builder(
            name = "Palette",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 127.17f)
                arcToRelative(96.48f, 96.48f, 0f, false, true, -2.39f, 22.18f)
                arcTo(24f, 24f, 0f, false, true, 198.21f, 168f)
                horizontalLineTo(152f)
                arcToRelative(24f, 24f, 0f, false, false, -24f, 24f)
                arcToRelative(24f, 24f, 0f, false, true, -32f, 22.61f)
                curveTo(58.73f, 201.44f, 32f, 169.81f, 32f, 128f)
                arcToRelative(96f, 96f, 0f, false, true, 95f, -96f)
                curveTo(179.84f, 31.47f, 223.55f, 74.35f, 224f, 127.17f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200.77f, 53.89f)
                arcTo(103.27f, 103.27f, 0f, false, false, 128f, 24f)
                horizontalLineToRelative(-1.07f)
                arcTo(104f, 104f, 0f, false, false, 24f, 128f)
                curveToRelative(0f, 43f, 26.58f, 79.06f, 69.36f, 94.17f)
                arcTo(32f, 32f, 0f, false, false, 136f, 192f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, -16f)
                horizontalLineToRelative(46.21f)
                arcToRelative(31.81f, 31.81f, 0f, false, false, 31.2f, -24.88f)
                arcToRelative(104.43f, 104.43f, 0f, false, false, 2.59f, -24f)
                arcTo(103.28f, 103.28f, 0f, false, false, 200.77f, 53.89f)
                close()
                moveToRelative(13f, 93.71f)
                arcTo(15.89f, 15.89f, 0f, false, true, 198.21f, 160f)
                horizontalLineTo(152f)
                arcToRelative(32f, 32f, 0f, false, false, -32f, 32f)
                arcToRelative(16f, 16f, 0f, false, true, -21.31f, 15.07f)
                curveTo(62.49f, 194.3f, 40f, 164f, 40f, 128f)
                arcToRelative(88f, 88f, 0f, false, true, 87.09f, -88f)
                horizontalLineToRelative(0.9f)
                arcToRelative(88.35f, 88.35f, 0f, false, true, 88f, 87.25f)
                arcTo(88.86f, 88.86f, 0f, false, true, 213.81f, 147.6f)
                close()
                moveTo(140f, 76f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 140f, 76f)
                close()
                moveTo(96f, 100f)
                arcTo(12f, 12f, 0f, true, true, 84f, 88f)
                arcTo(12f, 12f, 0f, false, true, 96f, 100f)
                close()
                moveToRelative(0f, 56f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 96f, 156f)
                close()
                moveToRelative(88f, -56f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 184f, 100f)
                close()
            }
        }.build()
        return _Palette!!
    }

@Suppress("ObjectPropertyName")
private var _Palette: ImageVector? = null
