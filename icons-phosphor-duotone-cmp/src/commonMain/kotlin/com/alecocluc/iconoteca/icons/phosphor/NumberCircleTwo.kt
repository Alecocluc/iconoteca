package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.NumberCircleTwo: ImageVector
    get() {
        if (_NumberCircleTwo != null) {
            return _NumberCircleTwo!!
        }
        _NumberCircleTwo = ImageVector.Builder(
            name = "NumberCircleTwo",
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
                moveTo(153.56f, 123.26f)
                lineTo(120f, 168f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, true, -6.4f, -12.8f)
                lineToRelative(43.17f, -57.56f)
                arcToRelative(16f, 16f, 0f, true, false, -27.86f, -15f)
                arcToRelative(8f, 8f, 0f, false, true, -15.09f, -5.34f)
                arcToRelative(32f, 32f, 0f, true, true, 55.74f, 29.93f)
                close()
                moveTo(232f, 128f)
                arcTo(104f, 104f, 0f, true, true, 128f, 24f)
                arcTo(104.11f, 104.11f, 0f, false, true, 232f, 128f)
                close()
                moveToRelative(-16f, 0f)
                arcToRelative(88f, 88f, 0f, true, false, -88f, 88f)
                arcTo(88.1f, 88.1f, 0f, false, false, 216f, 128f)
                close()
            }
        }.build()
        return _NumberCircleTwo!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircleTwo: ImageVector? = null
