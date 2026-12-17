package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Ladder: ImageVector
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
            ) {
                moveTo(211.76f, 214.63f)
                lineTo(160.26f, 73f)
                lineTo(170.8f, 44f)
                horizontalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(98.29f)
                lineToRelative(-62f, 170.63f)
                arcToRelative(4f, 4f, 0f, false, false, 2.39f, 5.13f)
                arcTo(4.16f, 4.16f, 0f, false, false, 40f, 220f)
                arcToRelative(4f, 4f, 0f, false, false, 3.76f, -2.63f)
                lineTo(54.44f, 188f)
                horizontalLineToRelative(55.49f)
                lineToRelative(-9.69f, 26.63f)
                arcToRelative(4f, 4f, 0f, false, false, 2.39f, 5.13f)
                arcTo(4.12f, 4.12f, 0f, false, false, 104f, 220f)
                arcToRelative(4f, 4f, 0f, false, false, 3.76f, -2.63f)
                lineTo(127.17f, 164f)
                horizontalLineToRelative(57.66f)
                lineToRelative(19.41f, 53.37f)
                arcTo(4f, 4f, 0f, false, false, 208f, 220f)
                arcToRelative(4.16f, 4.16f, 0f, false, false, 1.37f, -0.24f)
                arcTo(4f, 4f, 0f, false, false, 211.76f, 214.63f)
                close()
                moveTo(130.29f, 132f)
                horizontalLineTo(74.8f)
                lineTo(89.35f, 92f)
                horizontalLineToRelative(55.48f)
                close()
                moveToRelative(32f, -88f)
                lineTo(147.74f, 84f)
                horizontalLineTo(92.26f)
                lineTo(106.8f, 44f)
                close()
                moveTo(57.35f, 180f)
                lineToRelative(14.54f, -40f)
                horizontalLineToRelative(55.49f)
                lineToRelative(-14.55f, 40f)
                close()
                moveToRelative(72.72f, -24f)
                lineTo(156f, 84.7f)
                lineTo(181.92f, 156f)
                close()
            }
        }.build()
        return _Ladder!!
    }

@Suppress("ObjectPropertyName")
private var _Ladder: ImageVector? = null
