package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CaretLeft: ImageVector
    get() {
        if (_CaretLeft != null) {
            return _CaretLeft!!
        }
        _CaretLeft = ImageVector.Builder(
            name = "CaretLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(160f, 48f)
                verticalLineTo(208f)
                lineTo(80f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(163.06f, 40.61f)
                arcToRelative(8f, 8f, 0f, false, false, -8.72f, 1.73f)
                lineToRelative(-80f, 80f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 11.32f)
                lineToRelative(80f, 80f)
                arcTo(8f, 8f, 0f, false, false, 168f, 208f)
                verticalLineTo(48f)
                arcTo(8f, 8f, 0f, false, false, 163.06f, 40.61f)
                close()
                moveTo(152f, 188.69f)
                lineTo(91.31f, 128f)
                lineTo(152f, 67.31f)
                close()
            }
        }.build()
        return _CaretLeft!!
    }

@Suppress("ObjectPropertyName")
private var _CaretLeft: ImageVector? = null
