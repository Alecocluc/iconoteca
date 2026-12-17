package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.TurnSlightLeft: ImageVector
    get() {
        if (_TurnSlightLeft != null) {
            return _TurnSlightLeft!!
        }
        _TurnSlightLeft = ImageVector.Builder(
            name = "TurnSlightLeft",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.66f, 6f)
                verticalLineTo(4f)
                horizontalLineTo(6f)
                verticalLineToRelative(5.66f)
                horizontalLineToRelative(2f)
                verticalLineTo(7.41f)
                lineToRelative(5f, 5f)
                verticalLineTo(20f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-7.58f)
                curveToRelative(0f, -0.53f, -0.21f, -1.04f, -0.59f, -1.41f)
                lineToRelative(-5f, -5f)
                horizontalLineToRelative(2.25f)
                close()
            }
        }.build()
        return _TurnSlightLeft!!
    }

@Suppress("ObjectPropertyName")
private var _TurnSlightLeft: ImageVector? = null
