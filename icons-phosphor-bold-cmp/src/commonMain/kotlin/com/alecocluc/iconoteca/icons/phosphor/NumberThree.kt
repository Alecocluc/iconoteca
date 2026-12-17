package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.NumberThree: ImageVector
    get() {
        if (_NumberThree != null) {
            return _NumberThree!!
        }
        _NumberThree = ImageVector.Builder(
            name = "NumberThree",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 160f)
                arcTo(60f, 60f, 0f, false, true, 80f, 204.72f)
                arcToRelative(12f, 12f, 0f, true, true, 16f, -17.88f)
                arcTo(36f, 36f, 0f, true, false, 120f, 124f)
                arcToRelative(12f, 12f, 0f, false, true, -9.6f, -19.2f)
                lineTo(144f, 60f)
                horizontalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(80f)
                arcToRelative(12f, 12f, 0f, false, true, 9.6f, 19.2f)
                lineToRelative(-36.48f, 48.64f)
                arcTo(60.11f, 60.11f, 0f, false, true, 180f, 160f)
                close()
            }
        }.build()
        return _NumberThree!!
    }

@Suppress("ObjectPropertyName")
private var _NumberThree: ImageVector? = null
