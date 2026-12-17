package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.NumberCircleThree: ImageVector
    get() {
        if (_NumberCircleThree != null) {
            return _NumberCircleThree!!
        }
        _NumberCircleThree = ImageVector.Builder(
            name = "NumberCircleThree",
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
                moveToRelative(28f, -68f)
                arcToRelative(32f, 32f, 0f, false, true, -54.86f, 22.4f)
                arcToRelative(4f, 4f, 0f, true, true, 5.72f, -5.6f)
                arcTo(24f, 24f, 0f, true, false, 124f, 128f)
                arcToRelative(4f, 4f, 0f, false, true, -3.28f, -6.29f)
                lineTo(144.32f, 88f)
                horizontalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, true, 3.28f, 6.29f)
                lineTo(131.12f, 120.8f)
                arcTo(32.06f, 32.06f, 0f, false, true, 156f, 152f)
                close()
            }
        }.build()
        return _NumberCircleThree!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircleThree: ImageVector? = null
