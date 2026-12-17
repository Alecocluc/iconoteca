package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Datocms: ImageVector
    get() {
        if (_Datocms != null) {
            return _Datocms!!
        }
        _Datocms = ImageVector.Builder(
            name = "Datocms",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                horizontalLineTo(0.076f)
                verticalLineToRelative(24f)
                horizontalLineTo(12f)
                curveToRelative(5.964f, 0f, 11.924f, -5.373f, 11.924f, -11.998f)
                curveTo(23.924f, 5.376f, 17.963f, 0f, 12f, 0f)
                close()
                moveToRelative(0f, 17.453f)
                arcToRelative(5.453f, 5.453f, 0f, true, true, 5.455f, -5.451f)
                arcTo(5.45f, 5.45f, 0f, false, true, 12f, 17.452f)
                close()
            }
        }.build()
        return _Datocms!!
    }

@Suppress("ObjectPropertyName")
private var _Datocms: ImageVector? = null
