package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Baseui: ImageVector
    get() {
        if (_Baseui != null) {
            return _Baseui!!
        }
        _Baseui = ImageVector.Builder(
            name = "Baseui",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.082f, 6.562f)
                arcToRelative(0.52f, 0.52f, 0f, false, false, -0.546f, 0.529f)
                verticalLineTo(24f)
                arcToRelative(8.727f, 8.727f, 0f, false, false, 0.546f, -17.438f)
                moveTo(11.446f, 9.6f)
                verticalLineTo(24f)
                curveToRelative(-4.82f, 0f, -8.728f, -4.298f, -8.728f, -9.6f)
                verticalLineTo(0f)
                curveToRelative(4.82f, 0f, 8.728f, 4.298f, 8.728f, 9.6f)
                close()
            }
        }.build()
        return _Baseui!!
    }

@Suppress("ObjectPropertyName")
private var _Baseui: ImageVector? = null
