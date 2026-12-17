package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Dovetail: ImageVector
    get() {
        if (_Dovetail != null) {
            return _Dovetail!!
        }
        _Dovetail = ImageVector.Builder(
            name = "Dovetail",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 0f)
                lineTo(1.5f, 3f)
                lineToRelative(5.25f, 3f)
                verticalLineToRelative(6f)
                lineTo(12f, 9f)
                verticalLineTo(3f)
                close()
                moveToRelative(0f, 12f)
                lineTo(1.5f, 15f)
                lineToRelative(5.25f, 3f)
                verticalLineToRelative(6f)
                lineTo(12f, 21f)
                verticalLineToRelative(-6f)
                close()
                moveToRelative(10.5f, -6f)
                lineTo(12f, 8.966f)
                lineTo(17.25f, 12f)
                verticalLineToRelative(6f)
                lineToRelative(5.25f, -3f)
                verticalLineTo(9f)
                close()
            }
        }.build()
        return _Dovetail!!
    }

@Suppress("ObjectPropertyName")
private var _Dovetail: ImageVector? = null
