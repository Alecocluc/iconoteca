package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.NumberCircleFive: ImageVector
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
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(92f, 92f, 0f, true, true, 92f, -92f)
                arcTo(92.1f, 92.1f, 0f, false, true, 128f, 220f)
                close()
                moveTo(115.39f, 84f)
                lineToRelative(-5.87f, 35.21f)
                arcTo(33.26f, 33.26f, 0f, false, true, 124f, 116f)
                arcToRelative(32f, 32f, 0f, false, true, 0f, 64f)
                arcToRelative(31.62f, 31.62f, 0f, false, true, -22.86f, -9.2f)
                arcToRelative(4f, 4f, 0f, true, true, 5.72f, -5.6f)
                arcTo(23.67f, 23.67f, 0f, false, false, 124f, 172f)
                arcToRelative(24f, 24f, 0f, false, false, 0f, -48f)
                arcToRelative(23.67f, 23.67f, 0f, false, false, -17.14f, 6.8f)
                arcToRelative(4f, 4f, 0f, false, true, -6.81f, -3.46f)
                lineToRelative(8f, -48f)
                arcTo(4f, 4f, 0f, false, true, 112f, 76f)
                horizontalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                close()
            }
        }.build()
        return _NumberCircleFive!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircleFive: ImageVector? = null
