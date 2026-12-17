package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Zotero: ImageVector
    get() {
        if (_Zotero != null) {
            return _Zotero!!
        }
        _Zotero = ImageVector.Builder(
            name = "Zotero",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.231f, 2.462f)
                lineTo(7.18f, 20.923f)
                horizontalLineToRelative(14.564f)
                verticalLineTo(24f)
                horizontalLineTo(2.256f)
                verticalLineToRelative(-2.462f)
                lineTo(16.308f, 3.076f)
                horizontalLineTo(2.975f)
                verticalLineTo(0f)
                horizontalLineToRelative(18.256f)
                verticalLineToRelative(2.462f)
                close()
            }
        }.build()
        return _Zotero!!
    }

@Suppress("ObjectPropertyName")
private var _Zotero: ImageVector? = null
