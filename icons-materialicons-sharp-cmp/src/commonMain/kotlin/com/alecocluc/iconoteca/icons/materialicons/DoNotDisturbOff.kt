package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.DoNotDisturbOff: ImageVector
    get() {
        if (_DoNotDisturbOff != null) {
            return _DoNotDisturbOff!!
        }
        _DoNotDisturbOff = ImageVector.Builder(
            name = "DoNotDisturbOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 11f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-1.17f)
                lineToRelative(4.51f, 4.51f)
                arcTo(9.91f, 9.91f, 0f, false, false, 22f, 12f)
                curveToRelative(0f, -5.52f, -4.48f, -10f, -10f, -10f)
                curveToRelative(-2.04f, 0f, -3.93f, 0.61f, -5.51f, 1.66f)
                lineTo(13.83f, 11f)
                horizontalLineTo(17f)
                close()
                moveTo(1.39f, 4.22f)
                lineToRelative(2.27f, 2.27f)
                arcTo(9.91f, 9.91f, 0f, false, false, 2f, 12f)
                curveToRelative(0f, 5.52f, 4.48f, 10f, 10f, 10f)
                curveToRelative(2.04f, 0f, 3.93f, -0.61f, 5.51f, -1.66f)
                lineToRelative(2.27f, 2.27f)
                lineToRelative(1.41f, -1.41f)
                lineTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                close()
                moveTo(7f, 11f)
                horizontalLineToRelative(1.17f)
                lineToRelative(2f, 2f)
                horizontalLineTo(7f)
                verticalLineToRelative(-2f)
                close()
            }
        }.build()
        return _DoNotDisturbOff!!
    }

@Suppress("ObjectPropertyName")
private var _DoNotDisturbOff: ImageVector? = null
