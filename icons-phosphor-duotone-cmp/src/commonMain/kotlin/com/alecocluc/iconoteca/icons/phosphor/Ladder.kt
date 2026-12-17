package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Ladder: ImageVector
    get() {
        if (_Ladder != null) {
            return _Ladder!!
        }
        _Ladder = ImageVector.Builder(
            name = "Ladder",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(187.64f, 160f)
                horizontalLineTo(124.36f)
                lineTo(156f, 73f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(215.52f, 213.26f)
                lineTo(164.51f, 73f)
                lineToRelative(9.09f, -25f)
                horizontalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(4.58f)
                lineTo(32.48f, 213.26f)
                arcToRelative(8f, 8f, 0f, false, false, 4.79f, 10.26f)
                arcTo(8.14f, 8.14f, 0f, false, false, 40f, 224f)
                arcToRelative(8f, 8f, 0f, false, false, 7.52f, -5.27f)
                lineTo(57.24f, 192f)
                horizontalLineToRelative(47f)
                lineToRelative(-7.74f, 21.26f)
                arcToRelative(8f, 8f, 0f, false, false, 4.79f, 10.26f)
                arcTo(8.14f, 8.14f, 0f, false, false, 104f, 224f)
                arcToRelative(8f, 8f, 0f, false, false, 7.52f, -5.27f)
                lineTo(130f, 168f)
                horizontalLineTo(182f)
                lineToRelative(18.45f, 50.73f)
                arcTo(8f, 8f, 0f, false, false, 208f, 224f)
                arcToRelative(8.14f, 8.14f, 0f, false, false, 2.73f, -0.48f)
                arcTo(8f, 8f, 0f, false, false, 215.52f, 213.26f)
                close()
                moveToRelative(-88f, -85.26f)
                horizontalLineToRelative(-47f)
                lineTo(92.15f, 96f)
                horizontalLineToRelative(47f)
                close()
                moveToRelative(29.09f, -80f)
                lineTo(144.94f, 80f)
                horizontalLineTo(98f)
                lineTo(109.6f, 48f)
                close()
                moveTo(63.06f, 176f)
                lineTo(74.7f, 144f)
                horizontalLineToRelative(47f)
                lineTo(110f, 176f)
                close()
                moveToRelative(72.72f, -24f)
                lineTo(156f, 96.41f)
                lineTo(176.21f, 152f)
                close()
            }
        }.build()
        return _Ladder!!
    }

@Suppress("ObjectPropertyName")
private var _Ladder: ImageVector? = null
