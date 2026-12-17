package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.HeartStraight: ImageVector
    get() {
        if (_HeartStraight != null) {
            return _HeartStraight!!
        }
        _HeartStraight = ImageVector.Builder(
            name = "HeartStraight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220.18f, 59.79f)
                arcToRelative(54.05f, 54.05f, 0f, false, false, -76.31f, 0f)
                lineTo(128f, 74.51f)
                lineTo(112.13f, 59.74f)
                arcTo(54f, 54f, 0f, false, false, 35.8f, 136.15f)
                lineToRelative(89.35f, 90.66f)
                arcToRelative(4f, 4f, 0f, false, false, 5.7f, 0f)
                lineToRelative(89.33f, -90.64f)
                arcToRelative(54f, 54f, 0f, false, false, 0f, -76.38f)
                close()
                moveToRelative(-5.67f, 70.74f)
                lineTo(128f, 218.3f)
                lineTo(41.47f, 130.51f)
                arcToRelative(46f, 46f, 0f, false, true, 65.06f, -65.06f)
                lineToRelative(0.1f, 0.1f)
                lineToRelative(18.64f, 17.36f)
                arcToRelative(4f, 4f, 0f, false, false, 5.46f, 0f)
                lineToRelative(18.64f, -17.36f)
                lineToRelative(0.1f, -0.1f)
                arcToRelative(46f, 46f, 0f, true, true, 65f, 65.08f)
                close()
            }
        }.build()
        return _HeartStraight!!
    }

@Suppress("ObjectPropertyName")
private var _HeartStraight: ImageVector? = null
