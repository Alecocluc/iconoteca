package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Renault: ImageVector
    get() {
        if (_Renault != null) {
            return _Renault!!
        }
        _Renault = ImageVector.Builder(
            name = "Renault",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.463f, 11.99f)
                lineToRelative(-4.097f, -7.692f)
                lineToRelative(-0.924f, 1.707f)
                lineToRelative(3.213f, 5.985f)
                lineToRelative(-5.483f, 10.283f)
                lineTo(4.69f, 11.99f)
                lineTo(11.096f, 0f)
                horizontalLineTo(9.27f)
                lineTo(2.882f, 11.99f)
                lineTo(9.269f, 24f)
                horizontalLineToRelative(1.807f)
                close()
                moveToRelative(3.655f, 0f)
                lineTo(14.711f, 0f)
                horizontalLineToRelative(-1.807f)
                lineTo(6.517f, 11.99f)
                lineToRelative(4.117f, 7.712f)
                lineToRelative(0.904f, -1.707f)
                lineToRelative(-3.193f, -6.005f)
                lineToRelative(5.463f, -10.263f)
                lineTo(19.29f, 11.99f)
                lineTo(12.904f, 24f)
                horizontalLineToRelative(1.807f)
                close()
            }
        }.build()
        return _Renault!!
    }

@Suppress("ObjectPropertyName")
private var _Renault: ImageVector? = null
