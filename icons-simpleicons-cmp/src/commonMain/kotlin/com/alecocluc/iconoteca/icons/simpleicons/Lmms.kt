package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Lmms: ImageVector
    get() {
        if (_Lmms != null) {
            return _Lmms!!
        }
        _Lmms = ImageVector.Builder(
            name = "Lmms",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.714f, 0f)
                arcTo(1.71f, 1.71f, 0f, false, false, 0f, 1.714f)
                verticalLineToRelative(20.572f)
                curveTo(0f, 23.236f, 0.765f, 24f, 1.714f, 24f)
                horizontalLineToRelative(20.572f)
                arcTo(1.71f, 1.71f, 0f, false, false, 24f, 22.286f)
                verticalLineTo(1.714f)
                arcTo(1.71f, 1.71f, 0f, false, false, 22.286f, 0f)
                close()
                moveTo(12f, 3f)
                lineToRelative(9f, 5.143f)
                verticalLineToRelative(10.286f)
                lineToRelative(-3f, 1.714f)
                lineToRelative(-3f, -1.714f)
                verticalLineTo(15f)
                lineToRelative(3f, -1.714f)
                verticalLineTo(9.857f)
                lineTo(12f, 6.43f)
                lineTo(6f, 9.857f)
                verticalLineToRelative(3.429f)
                lineTo(9f, 15f)
                verticalLineToRelative(3.429f)
                lineToRelative(-3f, 1.714f)
                lineToRelative(-3f, -1.714f)
                verticalLineTo(8.143f)
                close()
            }
        }.build()
        return _Lmms!!
    }

@Suppress("ObjectPropertyName")
private var _Lmms: ImageVector? = null
