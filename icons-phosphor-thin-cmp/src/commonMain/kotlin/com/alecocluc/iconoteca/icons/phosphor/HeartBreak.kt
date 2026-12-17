package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.HeartBreak: ImageVector
    get() {
        if (_HeartBreak != null) {
            return _HeartBreak!!
        }
        _HeartBreak = ImageVector.Builder(
            name = "HeartBreak",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(178f, 36f)
                arcToRelative(57.59f, 57.59f, 0f, false, false, -41f, 17f)
                lineToRelative(-9f, 9f)
                lineToRelative(-9f, -9f)
                arcTo(58f, 58f, 0f, false, false, 20f, 94f)
                curveToRelative(0f, 28.59f, 18f, 58.47f, 53.4f, 88.79f)
                arcToRelative(333.81f, 333.81f, 0f, false, false, 52.7f, 36.73f)
                arcToRelative(4f, 4f, 0f, false, false, 3.8f, 0f)
                arcToRelative(333.81f, 333.81f, 0f, false, false, 52.7f, -36.73f)
                curveTo(218f, 152.47f, 236f, 122.59f, 236f, 94f)
                arcTo(58.07f, 58.07f, 0f, false, false, 178f, 36f)
                close()
                moveTo(128f, 211.42f)
                curveTo(114f, 203.46f, 28f, 152.07f, 28f, 94f)
                arcToRelative(50f, 50f, 0f, false, true, 85.36f, -35.36f)
                lineToRelative(9f, 9f)
                lineTo(109.17f, 80.8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 5.66f)
                lineToRelative(27.36f, 27.36f)
                lineToRelative(-19.36f, 19.35f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                lineTo(145f, 116.64f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -5.65f)
                lineTo(117.66f, 83.63f)
                lineToRelative(13.16f, -13.16f)
                horizontalLineToRelative(0f)
                lineToRelative(11.8f, -11.81f)
                arcTo(50f, 50f, 0f, false, true, 228f, 94f)
                curveTo(228f, 152f, 142f, 203.46f, 128f, 211.42f)
                close()
            }
        }.build()
        return _HeartBreak!!
    }

@Suppress("ObjectPropertyName")
private var _HeartBreak: ImageVector? = null
