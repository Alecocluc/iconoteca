package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Dunked: ImageVector
    get() {
        if (_Dunked != null) {
            return _Dunked!!
        }
        _Dunked = ImageVector.Builder(
            name = "Dunked",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.799f, 0f)
                verticalLineToRelative(19.8599f)
                arcTo(4.2002f, 4.2002f, 0f, false, false, 18.0003f, 24f)
                horizontalLineToRelative(4.2002f)
                verticalLineTo(4.1411f)
                arcTo(4.2002f, 4.2002f, 0f, false, false, 17.9992f, 0f)
                horizontalLineTo(13.798f)
                close()
                moveTo(6.2983f, 15.0014f)
                arcToRelative(4.5008f, 4.5008f, 0f, false, false, -4.4988f, 4.3906f)
                verticalLineToRelative(0.2224f)
                arcToRelative(4.5008f, 4.5008f, 0f, false, false, 8.9986f, 0f)
                verticalLineToRelative(-0.2154f)
                arcToRelative(4.5008f, 4.5008f, 0f, false, false, -4.4998f, -4.3986f)
                close()
            }
        }.build()
        return _Dunked!!
    }

@Suppress("ObjectPropertyName")
private var _Dunked: ImageVector? = null
