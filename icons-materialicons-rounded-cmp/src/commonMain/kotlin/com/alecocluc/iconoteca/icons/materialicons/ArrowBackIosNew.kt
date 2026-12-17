package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ArrowBackIosNew: ImageVector
    get() {
        if (_ArrowBackIosNew != null) {
            return _ArrowBackIosNew!!
        }
        _ArrowBackIosNew = ImageVector.Builder(
            name = "ArrowBackIosNew",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.88f, 2.88f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.77f, 0f)
                lineTo(6.7f, 11.29f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(8.41f, 8.41f)
                curveToRelative(0.49f, 0.49f, 1.28f, 0.49f, 1.77f, 0f)
                reflectiveCurveToRelative(0.49f, -1.28f, 0f, -1.77f)
                lineTo(9.54f, 12f)
                lineToRelative(7.35f, -7.35f)
                curveToRelative(0.48f, -0.49f, 0.48f, -1.28f, -0.01f, -1.77f)
                close()
            }
        }.build()
        return _ArrowBackIosNew!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBackIosNew: ImageVector? = null
