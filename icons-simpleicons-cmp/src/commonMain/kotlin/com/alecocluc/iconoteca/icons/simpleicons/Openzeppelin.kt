package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Openzeppelin: ImageVector
    get() {
        if (_Openzeppelin != null) {
            return _Openzeppelin!!
        }
        _Openzeppelin = ImageVector.Builder(
            name = "Openzeppelin",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.783f, 24f)
                horizontalLineTo(9.317f)
                lineToRelative(2.196f, -3.69f)
                arcToRelative(5.23f, 5.23f, 0f, false, true, 4.494f, -2.558f)
                horizontalLineToRelative(6.775f)
                close()
                moveTo(1.217f, 0f)
                horizontalLineToRelative(21.566f)
                lineToRelative(-3.718f, 6.247f)
                horizontalLineTo(1.217f)
                close()
                moveTo(9.76f, 9.763f)
                arcToRelative(5.73f, 5.73f, 0f, false, true, 4.92f, -2.795f)
                horizontalLineToRelative(4.01f)
                lineTo(8.498f, 24f)
                horizontalLineToRelative(-7.26f)
                close()
            }
        }.build()
        return _Openzeppelin!!
    }

@Suppress("ObjectPropertyName")
private var _Openzeppelin: ImageVector? = null
