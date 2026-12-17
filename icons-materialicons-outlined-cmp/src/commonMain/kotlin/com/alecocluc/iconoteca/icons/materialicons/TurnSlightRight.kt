package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.TurnSlightRight: ImageVector
    get() {
        if (_TurnSlightRight != null) {
            return _TurnSlightRight!!
        }
        _TurnSlightRight = ImageVector.Builder(
            name = "TurnSlightRight",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.34f, 6f)
                verticalLineTo(4f)
                horizontalLineTo(18f)
                verticalLineToRelative(5.66f)
                horizontalLineToRelative(-2f)
                verticalLineTo(7.41f)
                lineToRelative(-5f, 5f)
                verticalLineTo(20f)
                horizontalLineTo(9f)
                verticalLineToRelative(-7.58f)
                curveToRelative(0f, -0.53f, 0.21f, -1.04f, 0.59f, -1.41f)
                lineToRelative(5f, -5f)
                horizontalLineToRelative(-2.25f)
                close()
            }
        }.build()
        return _TurnSlightRight!!
    }

@Suppress("ObjectPropertyName")
private var _TurnSlightRight: ImageVector? = null
