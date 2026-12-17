package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.TurnSharpRight: ImageVector
    get() {
        if (_TurnSharpRight != null) {
            return _TurnSharpRight!!
        }
        _TurnSharpRight = ImageVector.Builder(
            name = "TurnSharpRight",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(18f, 6.83f)
                lineToRelative(1.59f, 1.59f)
                lineTo(21f, 7f)
                lineToRelative(-4f, -4f)
                lineToRelative(-4f, 4f)
                lineToRelative(1.41f, 1.41f)
                lineTo(16f, 6.83f)
                verticalLineTo(13f)
                horizontalLineTo(8f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(8f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(6.83f)
                close()
            }
        }.build()
        return _TurnSharpRight!!
    }

@Suppress("ObjectPropertyName")
private var _TurnSharpRight: ImageVector? = null
