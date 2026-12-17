package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PaperPlaneRight: ImageVector
    get() {
        if (_PaperPlaneRight != null) {
            return _PaperPlaneRight!!
        }
        _PaperPlaneRight = ImageVector.Builder(
            name = "PaperPlaneRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(225.86f, 110.48f)
                lineTo(57.8f, 14.58f)
                arcTo(20f, 20f, 0f, false, false, 29.16f, 38.67f)
                lineToRelative(30.61f, 89.21f)
                lineTo(29.16f, 217.33f)
                arcTo(20f, 20f, 0f, false, false, 48f, 244f)
                arcToRelative(20.1f, 20.1f, 0f, false, false, 9.81f, -2.58f)
                lineToRelative(0.09f, -0.06f)
                lineToRelative(168f, -96.07f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, -34.81f)
                close()
                moveTo(55.24f, 215.23f)
                lineTo(81f, 140f)
                horizontalLineToRelative(55f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(81.07f)
                lineTo(55.25f, 40.76f)
                lineToRelative(152.69f, 87.13f)
                close()
            }
        }.build()
        return _PaperPlaneRight!!
    }

@Suppress("ObjectPropertyName")
private var _PaperPlaneRight: ImageVector? = null
