package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Vega: ImageVector
    get() {
        if (_Vega != null) {
            return _Vega!!
        }
        _Vega = ImageVector.Builder(
            name = "Vega",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.39f, 8.693f)
                horizontalLineTo(24f)
                lineToRelative(-3.123f, -6.68f)
                close()
                moveTo(6.68f, 1.987f)
                horizontalLineTo(0f)
                lineTo(7.098f, 22.03f)
                horizontalLineToRelative(0.008f)
                lineToRelative(2.86f, -10.73f)
                close()
                moveToRelative(14.197f, -0.016f)
                lineToRelative(-7.098f, 20.042f)
                horizontalLineToRelative(-6.68f)
                lineTo(14.195f, 1.97f)
            }
        }.build()
        return _Vega!!
    }

@Suppress("ObjectPropertyName")
private var _Vega: ImageVector? = null
