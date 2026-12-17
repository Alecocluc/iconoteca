package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Kedro: ImageVector
    get() {
        if (_Kedro != null) {
            return _Kedro!!
        }
        _Kedro = ImageVector.Builder(
            name = "Kedro",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12f, 0f)
                lineToRelative(12f, 12f)
                lineToRelative(-12f, 12f)
                lineTo(0f, 12f)
                lineTo(12f, 0f)
                close()
            }
        }.build()
        return _Kedro!!
    }

@Suppress("ObjectPropertyName")
private var _Kedro: ImageVector? = null
