package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Openlayers: ImageVector
    get() {
        if (_Openlayers != null) {
            return _Openlayers!!
        }
        _Openlayers = ImageVector.Builder(
            name = "Openlayers",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.7f, 13.08f)
                arcToRelative(3.498f, 3.498f, 0f, false, true, -1.119f, 1.619f)
                lineToRelative(-7.426f, 6.196f)
                arcToRelative(5.137f, 5.137f, 0f, false, true, -6.317f, 0f)
                lineTo(1.412f, 14.7f)
                arcToRelative(3.578f, 3.578f, 0f, false, true, -1.12f, -1.62f)
                arcToRelative(3.298f, 3.298f, 0f, false, false, 1.12f, 3.639f)
                lineToRelative(7.426f, 6.196f)
                arcToRelative(5.137f, 5.137f, 0f, false, false, 6.317f, 0f)
                lineToRelative(7.426f, -6.196f)
                arcToRelative(3.298f, 3.298f, 0f, false, false, 1.12f, -3.639f)
                moveTo(8.838f, 1.086f)
                arcToRelative(5.137f, 5.137f, 0f, false, true, 6.317f, 0f)
                lineToRelative(7.426f, 6.196f)
                arcToRelative(3.298f, 3.298f, 0f, false, true, 0f, 5.258f)
                lineToRelative(-7.426f, 6.187f)
                arcToRelative(5.137f, 5.137f, 0f, false, true, -6.317f, 0f)
                lineTo(1.412f, 12.53f)
                arcToRelative(3.298f, 3.298f, 0f, false, true, 0f, -5.248f)
                close()
            }
        }.build()
        return _Openlayers!!
    }

@Suppress("ObjectPropertyName")
private var _Openlayers: ImageVector? = null
