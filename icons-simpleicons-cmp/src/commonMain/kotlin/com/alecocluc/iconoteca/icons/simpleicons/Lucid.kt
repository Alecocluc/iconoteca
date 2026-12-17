package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Lucid: ImageVector
    get() {
        if (_Lucid != null) {
            return _Lucid!!
        }
        _Lucid = ImageVector.Builder(
            name = "Lucid",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                lineTo(3.694f, 4.8f)
                verticalLineTo(24f)
                lineTo(12f, 19.2f)
                close()
                moveToRelative(0f, 19.2f)
                verticalLineToRelative(4.502f)
                horizontalLineToRelative(8.305f)
                verticalLineTo(14.4f)
                close()
            }
        }.build()
        return _Lucid!!
    }

@Suppress("ObjectPropertyName")
private var _Lucid: ImageVector? = null
