package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Tornado: ImageVector
    get() {
        if (_Tornado != null) {
            return _Tornado!!
        }
        _Tornado = ImageVector.Builder(
            name = "Tornado",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 3f)
                horizontalLineTo(1f)
                lineToRelative(11f, 19f)
                lineTo(23f, 3f)
                close()
                moveToRelative(-3.47f, 2f)
                lineToRelative(-1.74f, 3f)
                horizontalLineTo(6.21f)
                lineTo(4.47f, 5f)
                horizontalLineToRelative(15.06f)
                close()
                moveToRelative(-9.27f, 10f)
                horizontalLineToRelative(3.48f)
                lineTo(12f, 18.01f)
                lineTo(10.26f, 15f)
                close()
                moveToRelative(4.64f, -2f)
                horizontalLineTo(9.1f)
                lineToRelative(-1.74f, -3f)
                horizontalLineToRelative(9.27f)
                lineToRelative(-1.73f, 3f)
                close()
            }
        }.build()
        return _Tornado!!
    }

@Suppress("ObjectPropertyName")
private var _Tornado: ImageVector? = null
