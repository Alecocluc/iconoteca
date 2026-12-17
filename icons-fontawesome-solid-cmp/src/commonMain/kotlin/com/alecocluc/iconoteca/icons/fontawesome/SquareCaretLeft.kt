package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.SquareCaretLeft: ImageVector
    get() {
        if (_SquareCaretLeft != null) {
            return _SquareCaretLeft!!
        }
        _SquareCaretLeft = ImageVector.Builder(
            name = "SquareCaretLeft",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -320f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 32f)
                curveTo(28.7f, 32f, 0f, 60.7f, 0f, 96f)
                lineTo(0f, 416f)
                close()
                moveTo(128f, 256f)
                curveToRelative(0f, -6.7f, 2.8f, -13f, 7.7f, -17.6f)
                lineToRelative(112f, -104f)
                curveToRelative(7f, -6.5f, 17.2f, -8.2f, 25.9f, -4.4f)
                reflectiveCurveTo(288f, 142.5f, 288f, 152f)
                lineToRelative(0f, 208f)
                curveToRelative(0f, 9.5f, -5.7f, 18.2f, -14.4f, 22f)
                reflectiveCurveToRelative(-18.9f, 2.1f, -25.9f, -4.4f)
                lineToRelative(-112f, -104f)
                curveToRelative(-4.9f, -4.5f, -7.7f, -10.9f, -7.7f, -17.6f)
                close()
            }
        }.build()
        return _SquareCaretLeft!!
    }

@Suppress("ObjectPropertyName")
private var _SquareCaretLeft: ImageVector? = null
