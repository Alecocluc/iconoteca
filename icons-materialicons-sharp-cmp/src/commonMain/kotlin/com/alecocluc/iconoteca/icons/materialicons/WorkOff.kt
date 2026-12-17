package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.WorkOff: ImageVector
    get() {
        if (_WorkOff != null) {
            return _WorkOff!!
        }
        _WorkOff = ImageVector.Builder(
            name = "WorkOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-3.6f)
                lineTo(22f, 17.6f)
                verticalLineTo(6f)
                horizontalLineToRelative(-6f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineToRelative(-4f)
                curveToRelative(-0.98f, 0f, -1.79f, 0.71f, -1.96f, 1.64f)
                lineTo(10f, 5.6f)
                verticalLineTo(4f)
                close()
                moveTo(3.4f, 1.84f)
                lineTo(1.99f, 3.25f)
                lineTo(4.74f, 6f)
                horizontalLineTo(2.01f)
                lineTo(2f, 21f)
                horizontalLineToRelative(17.74f)
                lineToRelative(2f, 2f)
                lineToRelative(1.41f, -1.41f)
                close()
            }
        }.build()
        return _WorkOff!!
    }

@Suppress("ObjectPropertyName")
private var _WorkOff: ImageVector? = null
