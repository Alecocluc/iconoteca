package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.NumberCircleNine: ImageVector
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
                moveTo(146f, 76.82f)
                arcTo(36f, 36f, 0f, true, false, 127.94f, 144f)
                quadToRelative(0.94f, 0f, 1.89f, -0.06f)
                lineToRelative(-16.7f, 28f)
                arcToRelative(8f, 8f, 0f, false, false, 2.77f, 11f)
                arcToRelative(8f, 8f, 0f, false, false, 11f, -2.77f)
                lineTo(159.18f, 126f)
                arcTo(36.05f, 36.05f, 0f, false, false, 146f, 76.82f)
                close()
                moveTo(145.33f, 118f)
                lineToRelative(0f, 0f)
                arcTo(20f, 20f, 0f, true, true, 138f, 90.68f)
                arcTo(20f, 20f, 0f, false, true, 145.31f, 118f)
                close()
            }
        }.build()
        return _NumberCircleNine!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircleNine: ImageVector? = null
