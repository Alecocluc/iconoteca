package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.NumberCircleEight: ImageVector
    get() {
        if (_NumberCircleEight != null) {
            return _NumberCircleEight!!
        }
        _NumberCircleEight = ImageVector.Builder(
            name = "NumberCircleEight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(148f, 152f)
                arcToRelative(20f, 20f, 0f, true, true, -20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 148f, 152f)
                close()
                moveToRelative(-20f, -36f)
                arcToRelative(16f, 16f, 0f, true, false, -16f, -16f)
                arcTo(16f, 16f, 0f, false, false, 128f, 116f)
                close()
                moveToRelative(104f, 12f)
                arcTo(104f, 104f, 0f, true, true, 128f, 24f)
                arcTo(104.11f, 104.11f, 0f, false, true, 232f, 128f)
                close()
                moveToRelative(-68f, 24f)
                arcToRelative(35.93f, 35.93f, 0f, false, false, -14.19f, -28.61f)
                arcToRelative(32f, 32f, 0f, true, false, -43.62f, 0f)
                arcTo(36f, 36f, 0f, true, false, 164f, 152f)
                close()
            }
        }.build()
        return _NumberCircleEight!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircleEight: ImageVector? = null
