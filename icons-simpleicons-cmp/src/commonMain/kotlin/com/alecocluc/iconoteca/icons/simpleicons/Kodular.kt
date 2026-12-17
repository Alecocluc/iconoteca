package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Kodular: ImageVector
    get() {
        if (_Kodular != null) {
            return _Kodular!!
        }
        _Kodular = ImageVector.Builder(
            name = "Kodular",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.612f, 0f)
                arcToRelative(5.6f, 5.6f, 0f, false, true, 5.6f, 5.6f)
                verticalLineToRelative(4.934f)
                lineToRelative(2.44f, -2.44f)
                arcToRelative(4.48f, 4.48f, 0f, false, true, 6.336f, 0f)
                lineToRelative(-6.095f, 6.096f)
                lineToRelative(8.495f, 8.495f)
                arcToRelative(4.48f, 4.48f, 0f, false, true, -6.336f, 0f)
                lineToRelative(-4.84f, -4.84f)
                verticalLineTo(24f)
                arcToRelative(5.6f, 5.6f, 0f, false, true, -5.6f, -5.6f)
                close()
            }
        }.build()
        return _Kodular!!
    }

@Suppress("ObjectPropertyName")
private var _Kodular: ImageVector? = null
