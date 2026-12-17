package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CaretDoubleLeft: ImageVector
    get() {
        if (_CaretDoubleLeft != null) {
            return _CaretDoubleLeft!!
        }
        _CaretDoubleLeft = ImageVector.Builder(
            name = "CaretDoubleLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(200f, 48f)
                verticalLineTo(208f)
                lineToRelative(-80f, -80f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(203.06f, 40.61f)
                arcToRelative(8f, 8f, 0f, false, false, -8.72f, 1.73f)
                lineToRelative(-80f, 80f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 11.32f)
                lineToRelative(80f, 80f)
                arcTo(8f, 8f, 0f, false, false, 208f, 208f)
                verticalLineTo(48f)
                arcTo(8f, 8f, 0f, false, false, 203.06f, 40.61f)
                close()
                moveTo(192f, 188.69f)
                lineTo(131.31f, 128f)
                lineTo(192f, 67.31f)
                close()
                moveToRelative(-66.34f, 13.65f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineToRelative(-80f, -80f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.32f)
                lineToRelative(80f, -80f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                lineTo(51.31f, 128f)
                close()
            }
        }.build()
        return _CaretDoubleLeft!!
    }

@Suppress("ObjectPropertyName")
private var _CaretDoubleLeft: ImageVector? = null
