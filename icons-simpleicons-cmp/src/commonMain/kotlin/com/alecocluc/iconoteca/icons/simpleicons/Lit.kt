package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Lit: ImageVector
    get() {
        if (_Lit != null) {
            return _Lit!!
        }
        _Lit = ImageVector.Builder(
            name = "Lit",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.4f, 9.6f)
                lineToRelative(4.8f, 4.8f)
                verticalLineTo(24f)
                lineToRelative(-4.8f, -4.8f)
                verticalLineTo(9.6f)
                close()
                moveToRelative(4.8f, -4.8f)
                verticalLineToRelative(9.6f)
                lineTo(12f, 9.6f)
                verticalLineTo(0f)
                lineTo(7.2f, 4.8f)
                close()
                moveTo(12f, 9.6f)
                verticalLineToRelative(9.6f)
                lineToRelative(4.8f, -4.8f)
                verticalLineTo(4.8f)
                lineTo(12f, 9.6f)
                close()
                moveToRelative(4.8f, 4.8f)
                verticalLineTo(24f)
                lineToRelative(4.8f, -4.8f)
                verticalLineTo(9.6f)
                lineToRelative(-4.8f, 4.8f)
                close()
            }
        }.build()
        return _Lit!!
    }

@Suppress("ObjectPropertyName")
private var _Lit: ImageVector? = null
