package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.NumberCircleThree: ImageVector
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
                moveTo(160f, 152f)
                arcToRelative(36f, 36f, 0f, false, true, -61.71f, 25.19f)
                arcTo(8f, 8f, 0f, true, true, 109.71f, 166f)
                arcTo(20f, 20f, 0f, true, false, 124f, 132f)
                arcToRelative(8f, 8f, 0f, false, true, -6.55f, -12.59f)
                lineTo(136.63f, 92f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, true, 6.55f, 12.59f)
                lineToRelative(-21f, 30f)
                arcTo(36.07f, 36.07f, 0f, false, true, 160f, 152f)
                close()
                moveToRelative(72f, -24f)
                arcTo(104f, 104f, 0f, true, true, 128f, 24f)
                arcTo(104.11f, 104.11f, 0f, false, true, 232f, 128f)
                close()
                moveToRelative(-16f, 0f)
                arcToRelative(88f, 88f, 0f, true, false, -88f, 88f)
                arcTo(88.1f, 88.1f, 0f, false, false, 216f, 128f)
                close()
            }
        }.build()
        return _NumberCircleThree!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircleThree: ImageVector? = null
