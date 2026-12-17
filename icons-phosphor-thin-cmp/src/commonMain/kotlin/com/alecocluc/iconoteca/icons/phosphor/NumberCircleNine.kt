package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.NumberCircleNine: ImageVector
    get() {
        if (_NumberCircleNine != null) {
            return _NumberCircleNine!!
        }
        _NumberCircleNine = ImageVector.Builder(
            name = "NumberCircleNine",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(144f, 80.29f)
                arcToRelative(32f, 32f, 0f, true, false, -6.23f, 58.16f)
                lineTo(116.57f, 174f)
                arcToRelative(4f, 4f, 0f, false, false, 1.38f, 5.48f)
                arcToRelative(3.92f, 3.92f, 0f, false, false, 2f, 0.57f)
                arcToRelative(4f, 4f, 0f, false, false, 3.43f, -1.95f)
                lineTo(155.71f, 124f)
                arcTo(32f, 32f, 0f, false, false, 144f, 80.29f)
                close()
                moveTo(148.8f, 120f)
                lineToRelative(-0.06f, 0.09f)
                arcToRelative(22.62f, 22.62f, 0f, true, true, 0.06f, -0.09f)
                close()
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(92f, 92f, 0f, true, true, 92f, -92f)
                arcTo(92.1f, 92.1f, 0f, false, true, 128f, 220f)
                close()
            }
        }.build()
        return _NumberCircleNine!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircleNine: ImageVector? = null
