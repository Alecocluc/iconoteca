package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.KeyboardOptionKey: ImageVector
    get() {
        if (_KeyboardOptionKey != null) {
            return _KeyboardOptionKey!!
        }
        _KeyboardOptionKey = ImageVector.Builder(
            name = "KeyboardOptionKey",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 6f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(4f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-4f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                close()
                moveTo(9.58f, 6f)
                curveToRelative(-0.36f, -0.62f, -1.02f, -1f, -1.73f, -1f)
                horizontalLineTo(4f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(3.85f)
                lineToRelative(6.35f, 11f)
                curveToRelative(0.36f, 0.62f, 1.02f, 1f, 1.73f, 1f)
                horizontalLineTo(20f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-4.07f)
                lineTo(9.58f, 6f)
                close()
            }
        }.build()
        return _KeyboardOptionKey!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardOptionKey: ImageVector? = null
