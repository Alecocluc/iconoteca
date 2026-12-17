package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.LocalPostOffice: ImageVector
    get() {
        if (_LocalPostOffice != null) {
            return _LocalPostOffice!!
        }
        _LocalPostOffice = ImageVector.Builder(
            name = "LocalPostOffice",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 4f)
                horizontalLineTo(2.01f)
                verticalLineToRelative(16f)
                horizontalLineTo(22f)
                verticalLineTo(4f)
                close()
                moveToRelative(-2f, 4f)
                lineToRelative(-8f, 5f)
                lineToRelative(-8f, -5f)
                verticalLineTo(6f)
                lineToRelative(8f, 5f)
                lineToRelative(8f, -5f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _LocalPostOffice!!
    }

@Suppress("ObjectPropertyName")
private var _LocalPostOffice: ImageVector? = null
