package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.LabelImportant: ImageVector
    get() {
        if (_LabelImportant != null) {
            return _LabelImportant!!
        }
        _LabelImportant = ImageVector.Builder(
            name = "LabelImportant",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 18.99f)
                horizontalLineToRelative(11f)
                curveToRelative(0.67f, 0f, 1.27f, -0.32f, 1.63f, -0.83f)
                lineTo(21f, 12f)
                lineToRelative(-4.37f, -6.16f)
                curveTo(16.27f, 5.33f, 15.67f, 5f, 15f, 5f)
                horizontalLineTo(4f)
                lineToRelative(5f, 7f)
                lineToRelative(-5f, 6.99f)
                close()
            }
        }.build()
        return _LabelImportant!!
    }

@Suppress("ObjectPropertyName")
private var _LabelImportant: ImageVector? = null
