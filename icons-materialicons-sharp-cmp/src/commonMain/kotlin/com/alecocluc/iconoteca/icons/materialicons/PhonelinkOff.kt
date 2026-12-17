package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.PhonelinkOff: ImageVector
    get() {
        if (_PhonelinkOff != null) {
            return _PhonelinkOff!!
        }
        _PhonelinkOff = ImageVector.Builder(
            name = "PhonelinkOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(4.56f, 4f)
                lineToRelative(-2.5f, -2.49f)
                lineTo(4.56f, 4f)
                close()
                moveTo(24f, 8f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(4.61f)
                lineToRelative(2f, 2f)
                verticalLineTo(10f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(-1.61f)
                lineToRelative(3f, 3f)
                horizontalLineTo(24f)
                close()
                moveToRelative(-2f, -2f)
                verticalLineTo(4f)
                horizontalLineTo(7.39f)
                lineToRelative(2f, 2f)
                close()
                moveTo(2.06f, 1.51f)
                lineTo(0.65f, 2.92f)
                lineTo(2f, 4.27f)
                verticalLineTo(17f)
                horizontalLineTo(0f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(17.73f)
                lineToRelative(2.35f, 2.35f)
                lineToRelative(1.41f, -1.41f)
                lineTo(2.06f, 1.51f)
                close()
                moveTo(4f, 17f)
                verticalLineTo(6.27f)
                lineTo(14.73f, 17f)
                horizontalLineTo(4f)
                close()
            }
        }.build()
        return _PhonelinkOff!!
    }

@Suppress("ObjectPropertyName")
private var _PhonelinkOff: ImageVector? = null
