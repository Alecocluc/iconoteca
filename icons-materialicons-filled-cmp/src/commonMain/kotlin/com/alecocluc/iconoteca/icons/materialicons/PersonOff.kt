package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.PersonOff: ImageVector
    get() {
        if (_PersonOff != null) {
            return _PersonOff!!
        }
        _PersonOff = ImageVector.Builder(
            name = "PersonOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.65f, 5.82f)
                arcToRelative(3.999f, 3.999f, 0f, true, true, 5.53f, 5.53f)
                lineTo(8.65f, 5.82f)
                close()
                moveTo(20f, 17.17f)
                curveToRelative(-0.02f, -1.1f, -0.63f, -2.11f, -1.61f, -2.62f)
                curveToRelative(-0.54f, -0.28f, -1.13f, -0.54f, -1.77f, -0.76f)
                lineTo(20f, 17.17f)
                close()
                moveToRelative(1.19f, 4.02f)
                lineTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                lineToRelative(8.89f, 8.89f)
                curveToRelative(-1.81f, 0.23f, -3.39f, 0.79f, -4.67f, 1.45f)
                arcTo(2.97f, 2.97f, 0f, false, false, 4f, 17.22f)
                verticalLineTo(20f)
                horizontalLineToRelative(13.17f)
                lineToRelative(2.61f, 2.61f)
                lineToRelative(1.41f, -1.42f)
                close()
            }
        }.build()
        return _PersonOff!!
    }

@Suppress("ObjectPropertyName")
private var _PersonOff: ImageVector? = null
