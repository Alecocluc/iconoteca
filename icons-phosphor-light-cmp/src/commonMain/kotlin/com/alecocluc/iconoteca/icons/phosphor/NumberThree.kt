package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.NumberThree: ImageVector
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
                moveTo(174f, 160f)
                arcToRelative(54f, 54f, 0f, false, true, -90f, 40.25f)
                arcToRelative(6f, 6f, 0f, true, true, 8f, -8.94f)
                arcTo(42f, 42f, 0f, true, false, 120f, 118f)
                arcToRelative(6f, 6f, 0f, false, true, -4.8f, -9.6f)
                lineTo(156f, 54f)
                horizontalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(80f)
                arcToRelative(6f, 6f, 0f, false, true, 4.8f, 9.6f)
                lineToRelative(-41.67f, 55.55f)
                arcTo(54.1f, 54.1f, 0f, false, true, 174f, 160f)
                close()
            }
        }.build()
        return _NumberThree!!
    }

@Suppress("ObjectPropertyName")
private var _NumberThree: ImageVector? = null
