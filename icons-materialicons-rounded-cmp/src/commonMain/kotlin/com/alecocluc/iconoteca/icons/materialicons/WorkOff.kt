package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.WorkOff: ImageVector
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
                moveTo(4.11f, 2.54f)
                arcTo(0.996f, 0.996f, 0f, true, false, 2.7f, 3.95f)
                lineTo(4.74f, 6f)
                horizontalLineTo(4f)
                curveToRelative(-1.11f, 0f, -1.99f, 0.89f, -1.99f, 2f)
                lineTo(2f, 19f)
                curveToRelative(0f, 1.11f, 0.89f, 2f, 2f, 2f)
                horizontalLineToRelative(15.74f)
                lineToRelative(1.29f, 1.29f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(4.11f, 2.54f)
                close()
                moveTo(10f, 4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-3.6f)
                lineTo(22f, 17.6f)
                verticalLineTo(8f)
                curveToRelative(0f, -1.11f, -0.89f, -2f, -2f, -2f)
                horizontalLineToRelative(-4f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.11f, -0.89f, -2f, -2f, -2f)
                horizontalLineToRelative(-4f)
                curveToRelative(-0.99f, 0f, -1.8f, 0.7f, -1.96f, 1.64f)
                lineTo(10f, 5.6f)
                verticalLineTo(4f)
                close()
            }
        }.build()
        return _WorkOff!!
    }

@Suppress("ObjectPropertyName")
private var _WorkOff: ImageVector? = null
