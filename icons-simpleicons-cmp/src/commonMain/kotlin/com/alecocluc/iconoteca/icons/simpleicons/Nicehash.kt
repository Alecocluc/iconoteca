package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Nicehash: ImageVector
    get() {
        if (_Nicehash != null) {
            return _Nicehash!!
        }
        _Nicehash = ImageVector.Builder(
            name = "Nicehash",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 24f)
                curveToRelative(6.627f, 0f, 12f, -5.373f, 12f, -12f)
                horizontalLineToRelative(-8f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                horizontalLineTo(0f)
                curveToRelative(0f, 6.627f, 5.373f, 12f, 12f, 12f)
                close()
                moveTo(8f, 4f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveToRelative(4f, -4f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(8f)
                horizontalLineTo(12f)
                close()
            }
        }.build()
        return _Nicehash!!
    }

@Suppress("ObjectPropertyName")
private var _Nicehash: ImageVector? = null
