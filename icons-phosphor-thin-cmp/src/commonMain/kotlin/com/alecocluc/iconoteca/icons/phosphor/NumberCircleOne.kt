package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.NumberCircleOne: ImageVector
    get() {
        if (_NumberCircleOne != null) {
            return _NumberCircleOne!!
        }
        _NumberCircleOne = ImageVector.Builder(
            name = "NumberCircleOne",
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
                moveToRelative(8f, -140f)
                verticalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(87.47f)
                lineTo(110.22f, 99.33f)
                arcToRelative(4f, 4f, 0f, true, true, -4.44f, -6.66f)
                lineToRelative(24f, -16f)
                arcTo(4f, 4f, 0f, false, true, 136f, 80f)
                close()
            }
        }.build()
        return _NumberCircleOne!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircleOne: ImageVector? = null
