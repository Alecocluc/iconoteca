package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Suno: ImageVector
    get() {
        if (_Suno != null) {
            return _Suno!!
        }
        _Suno = ImageVector.Builder(
            name = "Suno",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.5f, 0f)
                curveTo(20.642f, 0f, 24f, 5.373f, 24f, 12f)
                horizontalLineToRelative(-9f)
                curveToRelative(0f, 6.627f, -3.358f, 12f, -7.5f, 12f)
                curveTo(3.358f, 24f, 0f, 18.627f, 0f, 12f)
                horizontalLineToRelative(9f)
                curveToRelative(0f, -6.627f, 3.358f, -12f, 7.5f, -12f)
                close()
            }
        }.build()
        return _Suno!!
    }

@Suppress("ObjectPropertyName")
private var _Suno: ImageVector? = null
