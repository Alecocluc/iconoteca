package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.TurnSharpLeft: ImageVector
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
                moveToRelative(8f, 6.83f)
                lineToRelative(0.88f, 0.88f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(7.71f, 3.71f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineTo(3.71f, 6.29f)
                arcTo(0.996f, 0.996f, 0f, true, false, 5.12f, 7.7f)
                lineTo(6f, 6.83f)
                verticalLineTo(13f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(8f)
                verticalLineTo(6.83f)
                close()
            }
        }.build()
        return _TurnSharpLeft!!
    }

@Suppress("ObjectPropertyName")
private var _TurnSharpLeft: ImageVector? = null
