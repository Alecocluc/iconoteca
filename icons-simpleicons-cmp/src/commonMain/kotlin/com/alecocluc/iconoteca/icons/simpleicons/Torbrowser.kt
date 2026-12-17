package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Torbrowser: ImageVector
    get() {
        if (_Torbrowser != null) {
            return _Torbrowser!!
        }
        _Torbrowser = ImageVector.Builder(
            name = "Torbrowser",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 21.82f)
                verticalLineToRelative(-1.46f)
                arcTo(8.36f, 8.36f, 0f, false, false, 20.36f, 12f)
                arcTo(8.36f, 8.36f, 0f, false, false, 12f, 3.64f)
                verticalLineTo(2.18f)
                arcTo(9.83f, 9.83f, 0f, false, true, 21.82f, 12f)
                arcTo(9.83f, 9.83f, 0f, false, true, 12f, 21.82f)
                close()
                moveToRelative(0f, -5.09f)
                arcTo(4.74f, 4.74f, 0f, false, false, 16.73f, 12f)
                arcTo(4.74f, 4.74f, 0f, false, false, 12f, 7.27f)
                verticalLineTo(5.82f)
                arcTo(6.17f, 6.17f, 0f, false, true, 18.18f, 12f)
                arcTo(6.17f, 6.17f, 0f, false, true, 12f, 18.18f)
                close()
                moveToRelative(0f, -7.27f)
                arcTo(2.54f, 2.54f, 0f, false, true, 14.55f, 12f)
                arcTo(2.54f, 2.54f, 0f, false, true, 12f, 14.54f)
                close()
                moveTo(0f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 12f, 0f)
                arcTo(12f, 12f, 0f, false, false, 0f, 12f)
                close()
            }
        }.build()
        return _Torbrowser!!
    }

@Suppress("ObjectPropertyName")
private var _Torbrowser: ImageVector? = null
