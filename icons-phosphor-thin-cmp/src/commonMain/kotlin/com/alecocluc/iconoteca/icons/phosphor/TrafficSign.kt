package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.TrafficSign: ImageVector
    get() {
        if (_TrafficSign != null) {
            return _TrafficSign!!
        }
        _TrafficSign = ImageVector.Builder(
            name = "TrafficSign",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240.32f, 119.12f)
                lineTo(136.88f, 15.68f)
                arcToRelative(12.55f, 12.55f, 0f, false, false, -17.76f, 0f)
                lineTo(15.68f, 119.12f)
                arcToRelative(12.55f, 12.55f, 0f, false, false, 0f, 17.76f)
                lineTo(119.12f, 240.32f)
                horizontalLineToRelative(0f)
                arcToRelative(12.55f, 12.55f, 0f, false, false, 17.76f, 0f)
                lineTo(240.32f, 136.88f)
                arcToRelative(12.55f, 12.55f, 0f, false, false, 0f, -17.76f)
                close()
                moveToRelative(-5.66f, 12.1f)
                lineTo(131.22f, 234.67f)
                arcToRelative(4.56f, 4.56f, 0f, false, true, -6.44f, 0f)
                horizontalLineToRelative(0f)
                lineTo(21.33f, 131.22f)
                arcToRelative(4.55f, 4.55f, 0f, false, true, 0f, -6.44f)
                lineTo(124.78f, 21.33f)
                arcToRelative(4.56f, 4.56f, 0f, false, true, 6.44f, 0f)
                lineTo(234.67f, 124.78f)
                arcToRelative(4.55f, 4.55f, 0f, false, true, 0f, 6.44f)
                close()
                moveToRelative(-63.83f, -14f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 5.66f)
                lineToRelative(-24f, 24f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineTo(158.34f, 124f)
                horizontalLineTo(112f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineToRelative(-8f)
                arcToRelative(28f, 28f, 0f, false, true, 28f, -28f)
                horizontalLineToRelative(46.34f)
                lineTo(141.17f, 98.83f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                close()
            }
        }.build()
        return _TrafficSign!!
    }

@Suppress("ObjectPropertyName")
private var _TrafficSign: ImageVector? = null
