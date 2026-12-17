package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Angular: ImageVector
    get() {
        if (_Angular != null) {
            return _Angular!!
        }
        _Angular = ImageVector.Builder(
            name = "Angular",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.712f, 17.711f)
                horizontalLineTo(7.288f)
                lineToRelative(-1.204f, 2.916f)
                lineTo(12f, 24f)
                lineToRelative(5.916f, -3.373f)
                lineToRelative(-1.204f, -2.916f)
                close()
                moveTo(14.692f, 0f)
                lineToRelative(7.832f, 16.855f)
                lineToRelative(0.814f, -12.856f)
                lineTo(14.692f, 0f)
                close()
                moveTo(9.308f, 0f)
                lineTo(0.662f, 3.999f)
                lineToRelative(0.814f, 12.856f)
                lineTo(9.308f, 0f)
                close()
                moveToRelative(-0.405f, 13.93f)
                horizontalLineToRelative(6.198f)
                lineTo(12f, 6.396f)
                lineTo(8.903f, 13.93f)
                close()
            }
        }.build()
        return _Angular!!
    }

@Suppress("ObjectPropertyName")
private var _Angular: ImageVector? = null
