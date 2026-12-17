package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.TakeoutDining: ImageVector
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
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.26f, 11f)
                horizontalLineToRelative(13.48f)
                lineToRelative(-0.67f, 9f)
                horizontalLineTo(5.93f)
                lineToRelative(-0.67f, -9f)
                close()
                moveToRelative(3.76f, -7f)
                horizontalLineToRelative(5.95f)
                lineTo(19f, 7.38f)
                lineToRelative(1.59f, -1.59f)
                lineTo(22f, 7.21f)
                lineTo(19.21f, 10f)
                horizontalLineTo(4.79f)
                lineTo(2f, 7.21f)
                lineTo(3.41f, 5.8f)
                lineTo(5f, 7.38f)
                lineTo(9.02f, 4f)
                close()
            }
        }.build()
        return _TakeoutDining!!
    }

@Suppress("ObjectPropertyName")
private var _TakeoutDining: ImageVector? = null
