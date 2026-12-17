package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.NumberCircleSeven: ImageVector
    get() {
        if (_NumberCircleSeven != null) {
            return _NumberCircleSeven!!
        }
        _NumberCircleSeven = ImageVector.Builder(
            name = "NumberCircleSeven",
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
                moveTo(155.28f, 85.71f)
                arcToRelative(4f, 4f, 0f, false, true, 0.48f, 3.66f)
                lineToRelative(-32f, 88f)
                arcTo(4f, 4f, 0f, false, true, 120f, 180f)
                arcToRelative(4.12f, 4.12f, 0f, false, true, -1.37f, -0.24f)
                arcToRelative(4f, 4f, 0f, false, true, -2.39f, -5.13f)
                lineTo(146.29f, 92f)
                horizontalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(48f)
                arcTo(4f, 4f, 0f, false, true, 155.28f, 85.71f)
                close()
            }
        }.build()
        return _NumberCircleSeven!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircleSeven: ImageVector? = null
