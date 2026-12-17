package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Science: ImageVector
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
                moveTo(19.8f, 18.4f)
                lineTo(14f, 10.67f)
                verticalLineTo(6.5f)
                lineToRelative(1.35f, -1.69f)
                curveToRelative(0.26f, -0.33f, 0.03f, -0.81f, -0.39f, -0.81f)
                horizontalLineTo(9.04f)
                curveToRelative(-0.42f, 0f, -0.65f, 0.48f, -0.39f, 0.81f)
                lineTo(10f, 6.5f)
                verticalLineToRelative(4.17f)
                lineTo(4.2f, 18.4f)
                curveToRelative(-0.49f, 0.66f, -0.02f, 1.6f, 0.8f, 1.6f)
                horizontalLineToRelative(14f)
                curveToRelative(0.82f, 0f, 1.29f, -0.94f, 0.8f, -1.6f)
                close()
            }
        }.build()
        return _Science!!
    }

@Suppress("ObjectPropertyName")
private var _Science: ImageVector? = null
