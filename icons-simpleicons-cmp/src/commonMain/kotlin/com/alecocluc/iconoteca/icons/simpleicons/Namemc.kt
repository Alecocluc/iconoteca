package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Namemc: ImageVector
    get() {
        if (_Namemc != null) {
            return _Namemc!!
        }
        _Namemc = ImageVector.Builder(
            name = "Namemc",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(24f)
                verticalLineTo(0f)
                close()
                moveToRelative(4.8f, 4.8f)
                horizontalLineTo(16f)
                verticalLineTo(8f)
                horizontalLineToRelative(3.2f)
                verticalLineToRelative(11.2f)
                horizontalLineTo(16f)
                verticalLineTo(8f)
                horizontalLineTo(8f)
                verticalLineToRelative(11.2f)
                horizontalLineTo(4.8f)
                verticalLineTo(8f)
                close()
            }
        }.build()
        return _Namemc!!
    }

@Suppress("ObjectPropertyName")
private var _Namemc: ImageVector? = null
