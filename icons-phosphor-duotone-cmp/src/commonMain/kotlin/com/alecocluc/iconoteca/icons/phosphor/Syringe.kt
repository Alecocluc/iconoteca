package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Syringe: ImageVector
    get() {
        if (_Syringe != null) {
            return _Syringe!!
        }
        _Syringe = ImageVector.Builder(
            name = "Syringe",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(196f, 116f)
                lineToRelative(-89.66f, 89.66f)
                arcToRelative(8f, 8f, 0f, false, true, -5.65f, 2.34f)
                horizontalLineTo(48f)
                verticalLineTo(155.31f)
                arcToRelative(8f, 8f, 0f, false, true, 2.34f, -5.65f)
                lineTo(140f, 60f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(237.66f, 66.34f)
                lineToRelative(-48f, -48f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 11.32f)
                lineTo(196.69f, 48f)
                lineTo(168f, 76.69f)
                lineTo(133.66f, 42.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 11.32f)
                lineTo(128.69f, 60f)
                lineToRelative(-84f, 84f)
                arcTo(15.86f, 15.86f, 0f, false, false, 40f, 155.31f)
                verticalLineToRelative(49.38f)
                lineTo(18.34f, 226.34f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineTo(51.31f, 216f)
                horizontalLineToRelative(49.38f)
                arcTo(15.86f, 15.86f, 0f, false, false, 112f, 211.31f)
                lineToRelative(84f, -84f)
                lineToRelative(6.34f, 6.35f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                lineTo(179.31f, 88f)
                lineTo(208f, 59.31f)
                lineToRelative(18.34f, 18.35f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                close()
                moveTo(100.69f, 200f)
                horizontalLineTo(56f)
                verticalLineTo(155.31f)
                lineToRelative(18f, -18f)
                lineToRelative(20.34f, 20.35f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                lineTo(85.31f, 126f)
                lineTo(98f, 113.31f)
                lineToRelative(20.34f, 20.35f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                lineTo(109.31f, 102f)
                lineTo(140f, 71.31f)
                lineTo(184.69f, 116f)
                close()
            }
        }.build()
        return _Syringe!!
    }

@Suppress("ObjectPropertyName")
private var _Syringe: ImageVector? = null
