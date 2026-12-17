package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Ladder: ImageVector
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
                moveTo(219.27f, 211.9f)
                lineTo(168.77f, 73f)
                lineToRelative(7.63f, -21f)
                horizontalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, false, -1.11f, 23.94f)
                lineToRelative(-58.16f, 160f)
                arcToRelative(12f, 12f, 0f, false, false, 7.17f, 15.37f)
                arcTo(11.83f, 11.83f, 0f, false, false, 40f, 228f)
                arcToRelative(12f, 12f, 0f, false, false, 11.28f, -7.9f)
                lineTo(60f, 196f)
                horizontalLineTo(98.5f)
                lineToRelative(-5.78f, 15.9f)
                arcToRelative(12f, 12f, 0f, false, false, 7.18f, 15.37f)
                arcToRelative(11.79f, 11.79f, 0f, false, false, 4.1f, 0.73f)
                arcToRelative(12f, 12f, 0f, false, false, 11.28f, -7.9f)
                lineTo(132.77f, 172f)
                horizontalLineToRelative(46.46f)
                lineToRelative(17.49f, 48.1f)
                arcTo(12f, 12f, 0f, false, false, 208f, 228f)
                arcToRelative(11.83f, 11.83f, 0f, false, false, 4.1f, -0.73f)
                arcTo(12f, 12f, 0f, false, false, 219.27f, 211.9f)
                close()
                moveTo(124.69f, 124f)
                horizontalLineTo(86.22f)
                lineTo(95f, 100f)
                horizontalLineToRelative(38.46f)
                close()
                moveToRelative(17.45f, -48f)
                horizontalLineTo(103.68f)
                lineToRelative(8.73f, -24f)
                horizontalLineToRelative(38.46f)
                close()
                moveTo(68.77f, 172f)
                lineToRelative(8.73f, -24f)
                horizontalLineTo(116f)
                lineToRelative(-8.73f, 24f)
                close()
                moveToRelative(72.73f, -24f)
                lineTo(156f, 108.11f)
                lineTo(170.5f, 148f)
                close()
            }
        }.build()
        return _Ladder!!
    }

@Suppress("ObjectPropertyName")
private var _Ladder: ImageVector? = null
