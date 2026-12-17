package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Martini: ImageVector
    get() {
        if (_Martini != null) {
            return _Martini!!
        }
        _Martini = ImageVector.Builder(
            name = "Martini",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236.24f, 44.24f)
                arcTo(6f, 6f, 0f, false, false, 232f, 34f)
                horizontalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, -4.24f, 10.24f)
                lineTo(122f, 146.49f)
                verticalLineTo(210f)
                horizontalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(80f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(134f)
                verticalLineTo(146.49f)
                close()
                moveTo(70.49f, 78f)
                horizontalLineToRelative(115f)
                lineTo(128f, 135.51f)
                close()
                moveToRelative(147f, -32f)
                lineToRelative(-20f, 20f)
                horizontalLineToRelative(-139f)
                lineToRelative(-20f, -20f)
                close()
            }
        }.build()
        return _Martini!!
    }

@Suppress("ObjectPropertyName")
private var _Martini: ImageVector? = null
