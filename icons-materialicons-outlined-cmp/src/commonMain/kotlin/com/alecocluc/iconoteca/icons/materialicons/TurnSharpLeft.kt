package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.TurnSharpLeft: ImageVector
    get() {
        if (_TurnSharpLeft != null) {
            return _TurnSharpLeft!!
        }
        _TurnSharpLeft = ImageVector.Builder(
            name = "TurnSharpLeft",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 6.83f)
                lineTo(4.41f, 8.41f)
                lineTo(3f, 7f)
                lineToRelative(4f, -4f)
                lineToRelative(4f, 4f)
                lineToRelative(-1.41f, 1.41f)
                lineTo(8f, 6.83f)
                verticalLineTo(13f)
                horizontalLineToRelative(8f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-6f)
                horizontalLineTo(8f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineTo(6.83f)
                close()
            }
        }.build()
        return _TurnSharpLeft!!
    }

@Suppress("ObjectPropertyName")
private var _TurnSharpLeft: ImageVector? = null
