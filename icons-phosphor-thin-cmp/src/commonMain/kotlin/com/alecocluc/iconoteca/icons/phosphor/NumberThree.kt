package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.NumberThree: ImageVector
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
                moveTo(172f, 160f)
                arcToRelative(52f, 52f, 0f, false, true, -86.67f, 38.76f)
                arcToRelative(4f, 4f, 0f, true, true, 5.34f, -6f)
                arcTo(44f, 44f, 0f, true, false, 120f, 116f)
                arcToRelative(4f, 4f, 0f, false, true, -3.2f, -6.4f)
                lineTo(160f, 52f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, true, 3.2f, 6.4f)
                lineToRelative(-43.61f, 58.15f)
                arcTo(52.08f, 52.08f, 0f, false, true, 172f, 160f)
                close()
            }
        }.build()
        return _NumberThree!!
    }

@Suppress("ObjectPropertyName")
private var _NumberThree: ImageVector? = null
