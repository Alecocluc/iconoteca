package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Mountains: ImageVector
    get() {
        if (_Mountains != null) {
            return _Mountains!!
        }
        _Mountains = ImageVector.Builder(
            name = "Mountains",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(94.9f, 75.94f)
                lineTo(125.65f, 128f)
                horizontalLineTo(50.35f)
                lineTo(81.1f, 75.94f)
                arcTo(8f, 8f, 0f, false, true, 94.9f, 75.94f)
                close()
                moveTo(164f, 72f)
                arcToRelative(20f, 20f, 0f, true, false, -20f, -20f)
                arcTo(20f, 20f, 0f, false, false, 164f, 72f)
                close()
                moveToRelative(29.44f, 35.92f)
                arcToRelative(8f, 8f, 0f, false, false, -13.77f, 0f)
                lineToRelative(-33.06f, 55.79f)
                lineTo(168f, 200f)
                horizontalLineToRelative(80f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(164f, 80f)
                arcToRelative(28f, 28f, 0f, true, false, -28f, -28f)
                arcTo(28f, 28f, 0f, false, false, 164f, 80f)
                close()
                moveToRelative(0f, -40f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 164f, 40f)
                close()
                moveToRelative(90.88f, 155.92f)
                lineToRelative(-54.56f, -92.08f)
                arcTo(15.87f, 15.87f, 0f, false, false, 186.55f, 96f)
                horizontalLineToRelative(0f)
                arcToRelative(15.85f, 15.85f, 0f, false, false, -13.76f, 7.84f)
                lineTo(146.63f, 148f)
                lineToRelative(-44.84f, -76.1f)
                arcToRelative(16f, 16f, 0f, false, false, -27.58f, 0f)
                lineTo(1.11f, 195.94f)
                arcTo(8f, 8f, 0f, false, false, 8f, 208f)
                horizontalLineTo(248f)
                arcToRelative(8f, 8f, 0f, false, false, 6.88f, -12.08f)
                close()
                moveTo(88f, 80f)
                lineToRelative(23.57f, 40f)
                horizontalLineTo(64.43f)
                close()
                moveTo(22f, 192f)
                lineToRelative(33f, -56f)
                horizontalLineToRelative(66f)
                lineToRelative(18.74f, 31.8f)
                lineToRelative(0f, 0f)
                lineTo(154f, 192f)
                close()
                moveToRelative(150.57f, 0f)
                lineToRelative(-16.66f, -28.28f)
                lineTo(186.55f, 112f)
                lineTo(234f, 192f)
                close()
            }
        }.build()
        return _Mountains!!
    }

@Suppress("ObjectPropertyName")
private var _Mountains: ImageVector? = null
