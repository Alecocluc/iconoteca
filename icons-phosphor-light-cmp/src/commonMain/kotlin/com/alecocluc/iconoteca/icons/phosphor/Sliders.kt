package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Sliders: ImageVector
    get() {
        if (_Sliders != null) {
            return _Sliders!!
        }
        _Sliders = ImageVector.Builder(
            name = "Sliders",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(62f, 106.6f)
                verticalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(66.6f)
                arcToRelative(30f, 30f, 0f, false, false, 0f, 58.8f)
                verticalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(165.4f)
                arcToRelative(30f, 30f, 0f, false, false, 0f, -58.8f)
                close()
                moveTo(56f, 154f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 56f, 154f)
                close()
                moveToRelative(78f, -95.4f)
                verticalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(58.6f)
                arcToRelative(30f, 30f, 0f, false, false, 0f, 58.8f)
                verticalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(117.4f)
                arcToRelative(30f, 30f, 0f, false, false, 0f, -58.8f)
                close()
                moveTo(128f, 106f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 128f, 106f)
                close()
                moveToRelative(102f, 62f)
                arcToRelative(30.05f, 30.05f, 0f, false, false, -24f, -29.4f)
                verticalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(98.6f)
                arcToRelative(30f, 30f, 0f, false, false, 0f, 58.8f)
                verticalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(197.4f)
                arcTo(30.05f, 30.05f, 0f, false, false, 230f, 168f)
                close()
                moveToRelative(-30f, 18f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 200f, 186f)
                close()
            }
        }.build()
        return _Sliders!!
    }

@Suppress("ObjectPropertyName")
private var _Sliders: ImageVector? = null
