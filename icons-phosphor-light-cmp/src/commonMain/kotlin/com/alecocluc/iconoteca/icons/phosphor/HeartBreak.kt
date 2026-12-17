package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.HeartBreak: ImageVector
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
                moveTo(178f, 34f)
                arcToRelative(59.63f, 59.63f, 0f, false, false, -42.43f, 17.57f)
                lineTo(128f, 59.15f)
                lineToRelative(-7.57f, -7.58f)
                arcTo(60f, 60f, 0f, false, false, 18f, 94f)
                curveToRelative(0f, 29.2f, 18.2f, 59.59f, 54.1f, 90.31f)
                arcToRelative(334.68f, 334.68f, 0f, false, false, 53.06f, 37f)
                arcToRelative(6f, 6f, 0f, false, false, 5.68f, 0f)
                arcToRelative(334.68f, 334.68f, 0f, false, false, 53.06f, -37f)
                curveTo(219.8f, 153.59f, 238f, 123.2f, 238f, 94f)
                arcTo(60.07f, 60.07f, 0f, false, false, 178f, 34f)
                close()
                moveTo(128f, 209.11f)
                curveTo(111.59f, 199.64f, 30f, 149.72f, 30f, 94f)
                arcToRelative(48f, 48f, 0f, false, true, 81.94f, -33.94f)
                lineToRelative(7.57f, 7.57f)
                lineTo(107.76f, 79.39f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 8.49f)
                lineToRelative(25.94f, 25.94f)
                lineToRelative(-17.94f, 17.94f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, 8.48f)
                lineToRelative(22.19f, -22.18f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -8.49f)
                lineTo(120.49f, 83.63f)
                lineToRelative(23.57f, -23.57f)
                arcTo(48f, 48f, 0f, false, true, 226f, 94f)
                curveTo(226f, 149.72f, 144.41f, 199.64f, 128f, 209.11f)
                close()
            }
        }.build()
        return _HeartBreak!!
    }

@Suppress("ObjectPropertyName")
private var _HeartBreak: ImageVector? = null
