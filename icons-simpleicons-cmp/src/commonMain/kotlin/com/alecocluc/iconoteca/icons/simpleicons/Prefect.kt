package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Prefect: ImageVector
    get() {
        if (_Prefect != null) {
            return _Prefect!!
        }
        _Prefect = ImageVector.Builder(
            name = "Prefect",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 8.003f)
                lineTo(4.288f, 4.002f)
                lineTo(12f, 0f)
                lineToRelative(7.713f, 4f)
                verticalLineToRelative(8.004f)
                lineTo(12f, 16f)
                verticalLineToRelative(8f)
                lineToRelative(-7.71f, -4f)
                verticalLineToRelative(-8f)
                lineTo(12f, 16f)
                verticalLineTo(8.003f)
                close()
            }
        }.build()
        return _Prefect!!
    }

@Suppress("ObjectPropertyName")
private var _Prefect: ImageVector? = null
