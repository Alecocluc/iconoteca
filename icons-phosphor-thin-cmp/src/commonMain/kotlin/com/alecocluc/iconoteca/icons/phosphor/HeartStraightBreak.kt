package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.HeartStraightBreak: ImageVector
    get() {
        if (_HeartStraightBreak != null) {
            return _HeartStraightBreak!!
        }
        _HeartStraightBreak = ImageVector.Builder(
            name = "HeartStraightBreak",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220.21f, 59.8f)
                arcToRelative(54.06f, 54.06f, 0f, false, false, -76.34f, 0f)
                lineTo(128f, 75f)
                lineTo(112.18f, 59.8f)
                arcToRelative(54f, 54f, 0f, false, false, -76.4f, 76.35f)
                lineToRelative(89.37f, 90.66f)
                arcToRelative(4f, 4f, 0f, false, false, 5.7f, 0f)
                lineToRelative(89.36f, -90.64f)
                arcTo(54.07f, 54.07f, 0f, false, false, 220.21f, 59.8f)
                close()
                moveToRelative(-5.68f, 70.74f)
                lineTo(128f, 218.3f)
                lineTo(41.45f, 130.52f)
                arcToRelative(46f, 46f, 0f, false, true, 65.13f, -65f)
                lineToRelative(15.65f, 15.07f)
                lineToRelative(-13f, 12.52f)
                arcTo(4f, 4f, 0f, false, false, 108f, 96f)
                arcToRelative(4f, 4f, 0f, false, false, 1.17f, 2.86f)
                lineTo(138.35f, 128f)
                lineToRelative(-13.18f, 13.17f)
                arcToRelative(4f, 4f, 0f, true, false, 5.66f, 5.66f)
                lineToRelative(16f, -16f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -5.66f)
                lineTo(117.71f, 96f)
                lineToRelative(31.77f, -30.58f)
                arcToRelative(46f, 46f, 0f, true, true, 65.05f, 65.08f)
                close()
            }
        }.build()
        return _HeartStraightBreak!!
    }

@Suppress("ObjectPropertyName")
private var _HeartStraightBreak: ImageVector? = null
