package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Opnsense: ImageVector
    get() {
        if (_Opnsense != null) {
            return _Opnsense!!
        }
        _Opnsense = ImageVector.Builder(
            name = "Opnsense",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 0f)
                verticalLineToRelative(5.25f)
                horizontalLineToRelative(13.5f)
                verticalLineToRelative(13.5f)
                horizontalLineTo(24f)
                verticalLineTo(7.5f)
                lineTo(16.5f, 0f)
                close()
                moveToRelative(13.5f, 18.75f)
                horizontalLineTo(5.25f)
                verticalLineTo(5.25f)
                horizontalLineTo(0f)
                verticalLineTo(16.5f)
                lineTo(7.5f, 24f)
                horizontalLineToRelative(11.25f)
                close()
            }
        }.build()
        return _Opnsense!!
    }

@Suppress("ObjectPropertyName")
private var _Opnsense: ImageVector? = null
