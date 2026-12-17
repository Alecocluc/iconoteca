package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.HideImage: ImageVector
    get() {
        if (_HideImage != null) {
            return _HideImage!!
        }
        _HideImage = ImageVector.Builder(
            name = "HideImage",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(5.83f)
                lineTo(21f, 18.17f)
                verticalLineTo(5f)
                close()
                moveTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                lineTo(3f, 5.83f)
                verticalLineTo(19f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(13.17f)
                lineToRelative(1.61f, 1.61f)
                lineToRelative(1.41f, -1.41f)
                lineTo(2.81f, 2.81f)
                close()
                moveTo(6f, 17f)
                lineToRelative(3f, -4f)
                lineToRelative(2.25f, 3f)
                lineToRelative(0.82f, -1.1f)
                lineToRelative(2.1f, 2.1f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _HideImage!!
    }

@Suppress("ObjectPropertyName")
private var _HideImage: ImageVector? = null
