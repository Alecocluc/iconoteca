package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Notdef: ImageVector
    get() {
        if (_Notdef != null) {
            return _Notdef!!
        }
        _Notdef = ImageVector.Builder(
            name = "Notdef",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 390.3f)
                lineTo(153.5f, 256f)
                lineTo(64f, 121.7f)
                lineTo(64f, 390.3f)
                close()
                moveTo(102.5f, 448f)
                lineTo(281.5f, 448f)
                lineTo(192f, 313.7f)
                lineTo(102.5f, 448f)
                close()
                moveToRelative(128f, -192f)
                lineTo(320f, 390.3f)
                lineTo(320f, 121.7f)
                lineTo(230.5f, 256f)
                close()
                moveTo(281.5f, 64f)
                lineTo(102.5f, 64f)
                lineTo(192f, 198.3f)
                lineTo(281.5f, 64f)
                close()
                moveTo(0f, 48f)
                curveTo(0f, 21.5f, 21.5f, 0f, 48f, 0f)
                lineTo(336f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 416f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineTo(48f, 512f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineTo(0f, 48f)
                close()
            }
        }.build()
        return _Notdef!!
    }

@Suppress("ObjectPropertyName")
private var _Notdef: ImageVector? = null
