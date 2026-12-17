package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.NumberCircleEight: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 128f)
                arcToRelative(96f, 96f, 0f, true, true, -96f, -96f)
                arcTo(96f, 96f, 0f, false, true, 224f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(88f, 88f, 0f, true, true, 88f, -88f)
                arcTo(88.1f, 88.1f, 0f, false, true, 128f, 216f)
                close()
                moveToRelative(21.81f, -92.61f)
                arcToRelative(32f, 32f, 0f, true, false, -43.62f, 0f)
                arcToRelative(36f, 36f, 0f, true, false, 43.62f, 0f)
                close()
                moveTo(112f, 100f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 112f, 100f)
                close()
                moveToRelative(16f, 72f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 128f, 172f)
                close()
            }
        }.build()
        return _NumberCircleEight!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircleEight: ImageVector? = null
