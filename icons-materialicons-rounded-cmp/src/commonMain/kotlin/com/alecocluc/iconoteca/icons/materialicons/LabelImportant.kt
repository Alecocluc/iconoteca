package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.LabelImportant: ImageVector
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
                moveTo(5.94f, 18.99f)
                horizontalLineTo(15f)
                curveToRelative(0.65f, 0f, 1.26f, -0.31f, 1.63f, -0.84f)
                lineToRelative(3.95f, -5.57f)
                arcToRelative(0.99f, 0.99f, 0f, false, false, 0f, -1.16f)
                lineToRelative(-3.96f, -5.58f)
                arcTo(1.95f, 1.95f, 0f, false, false, 15f, 5f)
                horizontalLineTo(5.94f)
                curveToRelative(-0.81f, 0f, -1.28f, 0.93f, -0.81f, 1.59f)
                lineTo(9f, 12f)
                lineToRelative(-3.87f, 5.41f)
                curveToRelative(-0.47f, 0.66f, 0f, 1.58f, 0.81f, 1.58f)
                close()
            }
        }.build()
        return _LabelImportant!!
    }

@Suppress("ObjectPropertyName")
private var _LabelImportant: ImageVector? = null
