package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Inertia: ImageVector
    get() {
        if (_Inertia != null) {
            return _Inertia!!
        }
        _Inertia = ImageVector.Builder(
            name = "Inertia",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.901f, 5.331f)
                horizontalLineTo(0f)
                lineTo(6.669f, 12f)
                lineTo(0f, 18.669f)
                horizontalLineToRelative(6.901f)
                lineTo(13.571f, 12f)
                lineTo(6.9f, 5.331f)
                close()
                moveToRelative(10.43f, 0f)
                horizontalLineTo(10.43f)
                lineTo(17.099f, 12f)
                lineToRelative(-6.67f, 6.669f)
                horizontalLineToRelative(6.902f)
                lineTo(24f, 12f)
                lineToRelative(-6.669f, -6.669f)
                close()
            }
        }.build()
        return _Inertia!!
    }

@Suppress("ObjectPropertyName")
private var _Inertia: ImageVector? = null
