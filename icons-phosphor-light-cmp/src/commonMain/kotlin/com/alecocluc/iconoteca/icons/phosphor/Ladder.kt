package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Ladder: ImageVector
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
                moveTo(213.64f, 214f)
                lineTo(162.38f, 73f)
                lineToRelative(9.82f, -27f)
                horizontalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(7.43f)
                lineTo(34.36f, 214f)
                arcTo(6f, 6f, 0f, false, false, 38f, 221.64f)
                arcToRelative(6.15f, 6.15f, 0f, false, false, 2f, 0.36f)
                arcToRelative(6f, 6f, 0f, false, false, 5.64f, -3.95f)
                lineTo(55.84f, 190f)
                horizontalLineToRelative(51.23f)
                lineTo(98.36f, 214f)
                arcToRelative(6f, 6f, 0f, false, false, 3.59f, 7.69f)
                arcToRelative(6.15f, 6.15f, 0f, false, false, 2f, 0.36f)
                arcToRelative(6f, 6f, 0f, false, false, 5.64f, -3.95f)
                lineTo(128.57f, 166f)
                horizontalLineToRelative(54.86f)
                lineToRelative(18.93f, 52.05f)
                arcTo(6f, 6f, 0f, false, false, 208f, 222f)
                arcToRelative(6.15f, 6.15f, 0f, false, false, 2.05f, -0.36f)
                arcTo(6f, 6f, 0f, false, false, 213.64f, 214f)
                close()
                moveTo(128.89f, 130f)
                horizontalLineTo(77.66f)
                lineTo(90.75f, 94f)
                horizontalLineTo(142f)
                close()
                moveToRelative(30.54f, -84f)
                lineTo(146.34f, 82f)
                horizontalLineTo(95.11f)
                lineTo(108.2f, 46f)
                close()
                moveTo(60.2f, 178f)
                lineToRelative(13.09f, -36f)
                horizontalLineToRelative(51.23f)
                lineToRelative(-13.09f, 36f)
                close()
                moveToRelative(72.73f, -24f)
                lineTo(156f, 90.56f)
                lineTo(179.07f, 154f)
                close()
            }
        }.build()
        return _Ladder!!
    }

@Suppress("ObjectPropertyName")
private var _Ladder: ImageVector? = null
