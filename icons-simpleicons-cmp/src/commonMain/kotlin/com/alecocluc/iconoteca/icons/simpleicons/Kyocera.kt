package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Kyocera: ImageVector
    get() {
        if (_Kyocera != null) {
            return _Kyocera!!
        }
        _Kyocera = ImageVector.Builder(
            name = "Kyocera",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.677f, 4.645f)
                lineTo(2.323f, 12f)
                verticalLineTo(4.645f)
                horizontalLineToRelative(7.354f)
                close()
                moveToRelative(-7.354f, 14.71f)
                horizontalLineToRelative(7.355f)
                lineTo(2.323f, 12f)
                verticalLineToRelative(7.355f)
                close()
                moveToRelative(7.354f, 0f)
                lineTo(17.032f, 12f)
                lineTo(9.677f, 4.645f)
                verticalLineToRelative(14.71f)
                close()
                moveTo(21.677f, 0f)
                horizontalLineToRelative(-7.355f)
                lineTo(9.677f, 4.645f)
                horizontalLineToRelative(7.355f)
                verticalLineTo(12f)
                lineToRelative(4.645f, -4.645f)
                verticalLineTo(0f)
                close()
                moveToRelative(-12f, 19.355f)
                lineTo(14.323f, 24f)
                horizontalLineToRelative(7.355f)
                verticalLineToRelative(-7.355f)
                lineTo(17.032f, 12f)
                verticalLineToRelative(7.355f)
                horizontalLineTo(9.677f)
                close()
            }
        }.build()
        return _Kyocera!!
    }

@Suppress("ObjectPropertyName")
private var _Kyocera: ImageVector? = null
