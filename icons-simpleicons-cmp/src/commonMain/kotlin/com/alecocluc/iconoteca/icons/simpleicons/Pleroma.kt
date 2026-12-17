package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Pleroma: ImageVector
    get() {
        if (_Pleroma != null) {
            return _Pleroma!!
        }
        _Pleroma = ImageVector.Builder(
            name = "Pleroma",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.36f, 0f)
                arcTo(1.868f, 1.868f, 0f, false, false, 4.49f, 1.868f)
                verticalLineTo(24f)
                horizontalLineToRelative(5.964f)
                verticalLineTo(0f)
                close()
                moveToRelative(7.113f, 0f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(4.168f)
                arcToRelative(1.868f, 1.868f, 0f, false, false, 1.868f, -1.868f)
                verticalLineTo(0f)
                close()
                moveToRelative(0f, 18.036f)
                verticalLineTo(24f)
                horizontalLineToRelative(4.168f)
                arcToRelative(1.868f, 1.868f, 0f, false, false, 1.868f, -1.868f)
                verticalLineToRelative(-4.096f)
                close()
            }
        }.build()
        return _Pleroma!!
    }

@Suppress("ObjectPropertyName")
private var _Pleroma: ImageVector? = null
