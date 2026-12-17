package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.NumberCircleSeven: ImageVector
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
                moveTo(158.55f, 83.41f)
                arcToRelative(8f, 8f, 0f, false, true, 1f, 7.32f)
                lineToRelative(-32f, 88f)
                arcTo(8f, 8f, 0f, false, true, 120f, 184f)
                arcToRelative(7.9f, 7.9f, 0f, false, true, -2.73f, -0.48f)
                arcToRelative(8f, 8f, 0f, false, true, -4.79f, -10.25f)
                lineTo(140.58f, 96f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(48f)
                arcTo(8f, 8f, 0f, false, true, 158.55f, 83.41f)
                close()
            }
        }.build()
        return _NumberCircleSeven!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircleSeven: ImageVector? = null
