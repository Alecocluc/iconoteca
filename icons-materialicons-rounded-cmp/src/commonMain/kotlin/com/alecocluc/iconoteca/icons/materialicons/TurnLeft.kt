package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.TurnLeft: ImageVector
    get() {
        if (_TurnLeft != null) {
            return _TurnLeft!!
        }
        _TurnLeft = ImageVector.Builder(
            name = "TurnLeft",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.71f, 13.29f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, -1.41f, 0f)
                lineTo(3.71f, 10.7f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, 0f, -1.41f)
                lineTo(6.3f, 6.7f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, 1.41f)
                lineTo(6.83f, 9f)
                horizontalLineTo(15f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-8f)
                horizontalLineTo(6.83f)
                lineToRelative(0.88f, 0.88f)
                curveToRelative(0.39f, 0.39f, 0.39f, 1.02f, 0f, 1.41f)
                close()
            }
        }.build()
        return _TurnLeft!!
    }

@Suppress("ObjectPropertyName")
private var _TurnLeft: ImageVector? = null
