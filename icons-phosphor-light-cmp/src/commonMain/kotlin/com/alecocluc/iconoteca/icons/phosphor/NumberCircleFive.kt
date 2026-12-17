package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.NumberCircleFive: ImageVector
    get() {
        if (_NumberCircleFive != null) {
            return _NumberCircleFive!!
        }
        _NumberCircleFive = ImageVector.Builder(
            name = "NumberCircleFive",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(90f, 90f, 0f, true, true, 90f, -90f)
                arcTo(90.1f, 90.1f, 0f, false, true, 128f, 218f)
                close()
                moveTo(117.08f, 86f)
                lineToRelative(-5f, 30f)
                arcTo(36f, 36f, 0f, false, true, 124f, 114f)
                arcToRelative(34f, 34f, 0f, false, true, 0f, 68f)
                arcToRelative(33.6f, 33.6f, 0f, false, true, -24.29f, -9.8f)
                arcToRelative(6f, 6f, 0f, true, true, 8.58f, -8.4f)
                arcTo(21.65f, 21.65f, 0f, false, false, 124f, 170f)
                arcToRelative(22f, 22f, 0f, false, false, 0f, -44f)
                arcToRelative(21.65f, 21.65f, 0f, false, false, -15.71f, 6.2f)
                arcTo(6f, 6f, 0f, false, true, 98.08f, 127f)
                lineToRelative(8f, -48f)
                arcTo(6f, 6f, 0f, false, true, 112f, 74f)
                horizontalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                close()
            }
        }.build()
        return _NumberCircleFive!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircleFive: ImageVector? = null
