package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.NumberCircleThree: ImageVector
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
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(84f, 84f, 0f, true, true, 84f, -84f)
                arcTo(84.09f, 84.09f, 0f, false, true, 128f, 212f)
                close()
                moveToRelative(36f, -60f)
                arcToRelative(40f, 40f, 0f, false, true, -68.57f, 28f)
                arcToRelative(12f, 12f, 0f, true, true, 17.14f, -16.79f)
                arcTo(16f, 16f, 0f, true, false, 124f, 136f)
                arcToRelative(12f, 12f, 0f, false, true, -9.83f, -18.88f)
                lineTo(129f, 96f)
                horizontalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, true, 9.83f, 18.88f)
                lineToRelative(-18.34f, 26.2f)
                arcTo(40f, 40f, 0f, false, true, 164f, 152f)
                close()
            }
        }.build()
        return _NumberCircleThree!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircleThree: ImageVector? = null
