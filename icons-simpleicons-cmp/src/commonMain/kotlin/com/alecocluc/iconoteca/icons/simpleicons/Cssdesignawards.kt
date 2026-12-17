package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Cssdesignawards: ImageVector
    get() {
        if (_Cssdesignawards != null) {
            return _Cssdesignawards!!
        }
        _Cssdesignawards = ImageVector.Builder(
            name = "Cssdesignawards",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(7.46f, 0.93f)
                lineToRelative(-7.46f, 7.38f)
                lineToRelative(3.73f, 3.73f)
                lineToRelative(3.74f, 3.65f)
                lineToRelative(3.73f, 3.65f)
                lineToRelative(3.74f, -3.65f)
                lineToRelative(-7.47f, -7.38f)
                lineToRelative(7.47f, -7.4f)
                close()
                moveToRelative(5.33f, 3.73f)
                lineToRelative(-3.67f, 3.65f)
                lineToRelative(7.39f, 7.38f)
                lineToRelative(-7.46f, 7.4f)
                horizontalLineToRelative(7.46f)
                lineToRelative(3.76f, -3.66f)
                lineToRelative(3.73f, -3.73f)
                lineToRelative(-3.73f, -3.65f)
                lineToRelative(-3.74f, -3.73f)
                close()
            }
        }.build()
        return _Cssdesignawards!!
    }

@Suppress("ObjectPropertyName")
private var _Cssdesignawards: ImageVector? = null
