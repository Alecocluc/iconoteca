package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Kx: ImageVector
    get() {
        if (_Kx != null) {
            return _Kx!!
        }
        _Kx = ImageVector.Builder(
            name = "Kx",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 5.873f)
                horizontalLineToRelative(3.59f)
                verticalLineToRelative(12.254f)
                horizontalLineTo(0f)
                verticalLineTo(5.873f)
                close()
                moveToRelative(11.746f, 0f)
                lineTo(7.65f, 12f)
                lineToRelative(4.097f, 6.127f)
                horizontalLineTo(7.65f)
                lineTo(3.59f, 12f)
                lineToRelative(4.06f, -6.127f)
                horizontalLineToRelative(4.097f)
                close()
                moveToRelative(12.254f, 0f)
                lineTo(19.903f, 12f)
                lineTo(24f, 18.127f)
                horizontalLineToRelative(-4.097f)
                lineToRelative(-2.03f, -3.045f)
                lineToRelative(-2.03f, 3.045f)
                horizontalLineToRelative(-4.097f)
                lineTo(15.843f, 12f)
                lineToRelative(-4.097f, -6.127f)
                horizontalLineToRelative(4.097f)
                lineToRelative(2.03f, 3.082f)
                lineToRelative(2.03f, -3.082f)
                horizontalLineTo(24f)
                close()
            }
        }.build()
        return _Kx!!
    }

@Suppress("ObjectPropertyName")
private var _Kx: ImageVector? = null
