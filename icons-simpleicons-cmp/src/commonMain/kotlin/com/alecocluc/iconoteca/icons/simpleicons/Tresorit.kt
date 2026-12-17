package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Tresorit: ImageVector
    get() {
        if (_Tresorit != null) {
            return _Tresorit!!
        }
        _Tresorit = ImageVector.Builder(
            name = "Tresorit",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                lineTo(1.636f, 6f)
                verticalLineToRelative(12f)
                lineTo(12f, 24f)
                lineToRelative(10.364f, -6f)
                verticalLineTo(6f)
                close()
                moveTo(3.818f, 7.258f)
                lineTo(12f, 2.521f)
                lineToRelative(3.574f, 2.069f)
                lineToRelative(-11.756f, 6.753f)
                close()
                moveToRelative(16.364f, 9.484f)
                lineTo(12f, 21.48f)
                lineTo(3.82f, 16.742f)
                verticalLineTo(13.86f)
                lineToRelative(13.938f, -8.006f)
                lineToRelative(2.425f, 1.404f)
                close()
            }
        }.build()
        return _Tresorit!!
    }

@Suppress("ObjectPropertyName")
private var _Tresorit: ImageVector? = null
