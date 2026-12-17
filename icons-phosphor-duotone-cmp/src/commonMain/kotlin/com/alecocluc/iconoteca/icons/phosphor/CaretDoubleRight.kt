package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CaretDoubleRight: ImageVector
    get() {
        if (_CaretDoubleRight != null) {
            return _CaretDoubleRight!!
        }
        _CaretDoubleRight = ImageVector.Builder(
            name = "CaretDoubleRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(136f, 128f)
                lineTo(56f, 208f)
                verticalLineTo(48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(141.66f, 122.34f)
                lineToRelative(-80f, -80f)
                arcTo(8f, 8f, 0f, false, false, 48f, 48f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, 13.66f, 5.66f)
                lineToRelative(80f, -80f)
                arcTo(8f, 8f, 0f, false, false, 141.66f, 122.34f)
                close()
                moveTo(64f, 188.69f)
                verticalLineTo(67.31f)
                lineTo(124.69f, 128f)
                close()
                moveToRelative(157.66f, -55f)
                lineToRelative(-80f, 80f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineTo(204.69f, 128f)
                lineTo(130.34f, 53.66f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineToRelative(80f, 80f)
                arcTo(8f, 8f, 0f, false, true, 221.66f, 133.66f)
                close()
            }
        }.build()
        return _CaretDoubleRight!!
    }

@Suppress("ObjectPropertyName")
private var _CaretDoubleRight: ImageVector? = null
