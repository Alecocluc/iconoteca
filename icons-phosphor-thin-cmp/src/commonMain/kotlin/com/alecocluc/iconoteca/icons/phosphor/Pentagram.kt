package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Pentagram: ImageVector
    get() {
        if (_Pentagram != null) {
            return _Pentagram!!
        }
        _Pentagram = ImageVector.Builder(
            name = "Pentagram",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(235.39f, 92.29f)
                arcTo(11.82f, 11.82f, 0f, false, false, 224f, 84f)
                horizontalLineTo(160f)
                lineTo(139.42f, 20.47f)
                arcToRelative(11.93f, 11.93f, 0f, false, false, -22.83f, 0f)
                lineTo(96f, 84f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, -7f, 21.72f)
                lineTo(76.82f, 143f)
                lineTo(57f, 204.25f)
                arcToRelative(11.83f, 11.83f, 0f, false, false, 4.36f, 13.41f)
                arcToRelative(11.8f, 11.8f, 0f, false, false, 14.09f, 0f)
                lineTo(128f, 179.83f)
                lineToRelative(52.58f, 37.83f)
                arcToRelative(12f, 12f, 0f, false, false, 18.47f, -13.41f)
                lineTo(179.18f, 143f)
                lineTo(231f, 105.7f)
                arcTo(11.83f, 11.83f, 0f, false, false, 235.39f, 92.29f)
                close()
                moveTo(124.21f, 22.88f)
                arcToRelative(3.93f, 3.93f, 0f, false, true, 7.59f, 0f)
                lineTo(151.62f, 84f)
                horizontalLineTo(104.38f)
                close()
                moveTo(29.67f, 99.23f)
                arcTo(4f, 4f, 0f, false, true, 32f, 92f)
                horizontalLineTo(93.37f)
                lineToRelative(-14f, 43f)
                close()
                moveToRelative(41f, 112f)
                arcToRelative(4f, 4f, 0f, false, true, -6.15f, -4.47f)
                horizontalLineToRelative(0f)
                lineToRelative(19.08f, -58.8f)
                lineToRelative(37.51f, 27f)
                close()
                moveToRelative(15.52f, -71.26f)
                lineTo(101.78f, 92f)
                horizontalLineToRelative(52.44f)
                lineToRelative(15.55f, 47.93f)
                lineTo(128f, 170f)
                close()
                moveToRelative(105.21f, 66.79f)
                arcToRelative(4f, 4f, 0f, false, true, -6.17f, 4.46f)
                lineTo(134.85f, 174.9f)
                lineToRelative(37.51f, -27f)
                close()
                moveToRelative(34.9f, -107.5f)
                lineTo(176.59f, 135f)
                lineToRelative(-14f, -43f)
                horizontalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, true, 2.36f, 7.22f)
                close()
            }
        }.build()
        return _Pentagram!!
    }

@Suppress("ObjectPropertyName")
private var _Pentagram: ImageVector? = null
