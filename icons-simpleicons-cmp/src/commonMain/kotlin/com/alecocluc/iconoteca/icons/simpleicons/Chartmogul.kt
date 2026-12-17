package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Chartmogul: ImageVector
    get() {
        if (_Chartmogul != null) {
            return _Chartmogul!!
        }
        _Chartmogul = ImageVector.Builder(
            name = "Chartmogul",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.621f, 19.89f)
                verticalLineTo(8.75f)
                lineTo(2.867f, 19.89f)
                horizontalLineTo(0f)
                verticalLineTo(4.11f)
                horizontalLineToRelative(2.758f)
                verticalLineToRelative(11.112f)
                lineToRelative(7.754f, -11.113f)
                horizontalLineToRelative(2.867f)
                verticalLineToRelative(11.14f)
                lineTo(21.16f, 4.11f)
                horizontalLineTo(24f)
                verticalLineToRelative(15.782f)
                horizontalLineToRelative(-2.73f)
                verticalLineTo(8.75f)
                lineToRelative(-7.755f, 11.14f)
                close()
            }
        }.build()
        return _Chartmogul!!
    }

@Suppress("ObjectPropertyName")
private var _Chartmogul: ImageVector? = null
