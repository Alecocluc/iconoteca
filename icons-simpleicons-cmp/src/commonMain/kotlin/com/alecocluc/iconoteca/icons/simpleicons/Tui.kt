package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Tui: ImageVector
    get() {
        if (_Tui != null) {
            return _Tui!!
        }
        _Tui = ImageVector.Builder(
            name = "Tui",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 4.5167f)
                arcToRelative(2.117f, 2.117f, 0f, false, true, -2.117f, 2.117f)
                arcToRelative(2.117f, 2.117f, 0f, false, true, -2.117f, -2.117f)
                arcToRelative(2.117f, 2.117f, 0f, false, true, 2.117f, -2.117f)
                arcTo(2.117f, 2.117f, 0f, false, true, 24f, 4.5168f)
                close()
                moveTo(1.1397f, 7.7475f)
                horizontalLineToRelative(5.7055f)
                curveToRelative(0.5642f, 0f, 0.9806f, 0.1772f, 1.1465f, 0.9716f)
                curveToRelative(0.185f, 0.8836f, 0.1129f, 1.4986f, -0.8858f, 1.5686f)
                lineToRelative(-1.7909f, 0.132f)
                curveToRelative(1.318f, 8.3303f, 9.0277f, 11.0453f, 13.2221f, 2.073f)
                curveToRelative(0.6952f, -1.485f, 0.922f, -1.7548f, 1.6826f, -1.5663f)
                curveToRelative(1.0314f, 0.2561f, 1.1724f, 0.7899f, 0.677f, 2.2828f)
                curveToRelative(-3.6234f, 11.0566f, -15.8186f, 12.166f, -18.211f, -2.6044f)
                lineToRelative(-1.4546f, 0.105f)
                curveTo(0.0463f, 10.7942f, 0f, 9.7956f, 0f, 9.2404f)
                curveToRelative(0f, -1.0992f, 0.4074f, -1.493f, 1.1397f, -1.493f)
                close()
            }
        }.build()
        return _Tui!!
    }

@Suppress("ObjectPropertyName")
private var _Tui: ImageVector? = null
