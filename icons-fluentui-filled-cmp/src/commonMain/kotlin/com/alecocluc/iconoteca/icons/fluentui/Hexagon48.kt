package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Hexagon48: ImageVector
    get() {
        if (_Hexagon48 != null) {
            return _Hexagon48!!
        }
        _Hexagon48 = ImageVector.Builder(
            name = "Hexagon48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.43f, 6f)
                curveToRelative(-1.18f, 0f, -2.27f, 0.64f, -2.84f, 1.67f)
                lineTo(4.38f, 22.42f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, 3.16f)
                lineToRelative(8.2f, 14.75f)
                arcTo(3.25f, 3.25f, 0f, false, false, 15.44f, 42f)
                horizontalLineToRelative(17.15f)
                curveToRelative(1.17f, 0f, 2.26f, -0.64f, 2.84f, -1.67f)
                lineToRelative(8.2f, -14.75f)
                curveToRelative(0.55f, -0.98f, 0.55f, -2.18f, 0f, -3.16f)
                lineToRelative(-8.2f, -14.75f)
                arcTo(3.25f, 3.25f, 0f, false, false, 32.58f, 6f)
                horizontalLineTo(15.43f)
                close()
            }
        }.build()
        return _Hexagon48!!
    }

@Suppress("ObjectPropertyName")
private var _Hexagon48: ImageVector? = null
