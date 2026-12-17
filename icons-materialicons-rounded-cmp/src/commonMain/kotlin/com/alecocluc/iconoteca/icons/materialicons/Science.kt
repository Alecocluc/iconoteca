package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Science: ImageVector
    get() {
        if (_Science != null) {
            return _Science!!
        }
        _Science = ImageVector.Builder(
            name = "Science",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.54f, 17.73f)
                lineTo(15f, 11f)
                verticalLineTo(5f)
                horizontalLineToRelative(1f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineTo(8f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(6f)
                lineToRelative(-5.54f, 6.73f)
                curveToRelative(-0.32f, 0.39f, -0.46f, 0.83f, -0.46f, 1.27f)
                curveToRelative(0.01f, 1.03f, 0.82f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                curveToRelative(1.19f, 0f, 2f, -0.97f, 2f, -2f)
                curveToRelative(0f, -0.44f, -0.14f, -0.88f, -0.46f, -1.27f)
                close()
            }
        }.build()
        return _Science!!
    }

@Suppress("ObjectPropertyName")
private var _Science: ImageVector? = null
