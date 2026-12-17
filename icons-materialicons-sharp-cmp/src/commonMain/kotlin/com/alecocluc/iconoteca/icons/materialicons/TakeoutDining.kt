package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.TakeoutDining: ImageVector
    get() {
        if (_TakeoutDining != null) {
            return _TakeoutDining!!
        }
        _TakeoutDining = ImageVector.Builder(
            name = "TakeoutDining",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(22f, 7.46f)
                lineToRelative(-1.41f, -1.41f)
                lineTo(19f, 7.63f)
                lineToRelative(0.03f, -0.56f)
                lineTo(14.98f, 3f)
                horizontalLineTo(9.02f)
                lineTo(4.97f, 7.07f)
                lineToRelative(0.03f, 0.5f)
                lineToRelative(-1.59f, -1.56f)
                lineTo(2f, 7.44f)
                lineTo(4.66f, 10f)
                horizontalLineToRelative(14.69f)
                close()
                moveTo(5.93f, 20f)
                horizontalLineToRelative(12.14f)
                lineToRelative(0.63f, -8.45f)
                horizontalLineTo(5.3f)
                close()
            }
        }.build()
        return _TakeoutDining!!
    }

@Suppress("ObjectPropertyName")
private var _TakeoutDining: ImageVector? = null
