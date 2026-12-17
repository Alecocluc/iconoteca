package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Netapp: ImageVector
    get() {
        if (_Netapp != null) {
            return _Netapp!!
        }
        _Netapp = ImageVector.Builder(
            name = "Netapp",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 2f)
                verticalLineToRelative(20f)
                horizontalLineToRelative(9.33f)
                verticalLineTo(10f)
                horizontalLineToRelative(5.34f)
                verticalLineToRelative(12f)
                horizontalLineTo(24f)
                verticalLineTo(2f)
                close()
            }
        }.build()
        return _Netapp!!
    }

@Suppress("ObjectPropertyName")
private var _Netapp: ImageVector? = null
