package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.PaperPlane: ImageVector
    get() {
        if (_PaperPlane != null) {
            return _PaperPlane!!
        }
        _PaperPlane = ImageVector.Builder(
            name = "PaperPlane",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236.2f, 218.3f)
                arcToRelative(15.87f, 15.87f, 0f, false, true, -17.54f, 4.76f)
                lineTo(138.71f, 195.7f)
                arcToRelative(4f, 4f, 0f, false, true, -2.71f, -3.79f)
                verticalLineTo(120f)
                arcToRelative(8f, 8f, 0f, false, false, -8.53f, -8f)
                arcToRelative(8.19f, 8.19f, 0f, false, false, -7.47f, 8.26f)
                verticalLineToRelative(71.57f)
                arcToRelative(4f, 4f, 0f, false, true, -2.7f, 3.79f)
                lineToRelative(-80f, 27.44f)
                arcToRelative(16f, 16f, 0f, false, true, -19.25f, -22.92f)
                lineTo(114f, 32.13f)
                arcToRelative(16f, 16f, 0f, false, true, 27.89f, 0f)
                lineTo(237.9f, 200.09f)
                arcTo(15.89f, 15.89f, 0f, false, true, 236.2f, 218.3f)
                close()
            }
        }.build()
        return _PaperPlane!!
    }

@Suppress("ObjectPropertyName")
private var _PaperPlane: ImageVector? = null
