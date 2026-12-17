package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Dog: ImageVector
    get() {
        if (_Dog != null) {
            return _Dog!!
        }
        _Dog = ImageVector.Builder(
            name = "Dog",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 120.38f)
                verticalLineTo(184f)
                arcToRelative(32f, 32f, 0f, false, true, -32f, 32f)
                horizontalLineTo(80f)
                arcToRelative(32f, 32f, 0f, false, true, -32f, -32f)
                verticalLineTo(120.38f)
                lineTo(104f, 48f)
                horizontalLineToRelative(48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(239.71f, 125f)
                lineToRelative(-16.42f, -88f)
                arcToRelative(16f, 16f, 0f, false, false, -19.61f, -12.58f)
                lineToRelative(-0.31f, 0.09f)
                lineTo(150.85f, 40f)
                horizontalLineToRelative(-45.7f)
                lineTo(52.63f, 24.56f)
                lineToRelative(-0.31f, -0.09f)
                arcTo(16f, 16f, 0f, false, false, 32.71f, 37.05f)
                lineTo(16.29f, 125f)
                arcToRelative(15.77f, 15.77f, 0f, false, false, 9.12f, 17.52f)
                arcTo(16.26f, 16.26f, 0f, false, false, 32.12f, 144f)
                arcTo(15.48f, 15.48f, 0f, false, false, 40f, 141.84f)
                verticalLineTo(184f)
                arcToRelative(40f, 40f, 0f, false, false, 40f, 40f)
                horizontalLineToRelative(96f)
                arcToRelative(40f, 40f, 0f, false, false, 40f, -40f)
                verticalLineTo(141.85f)
                arcToRelative(15.5f, 15.5f, 0f, false, false, 7.87f, 2.16f)
                arcToRelative(16.31f, 16.31f, 0f, false, false, 6.72f, -1.47f)
                arcTo(15.77f, 15.77f, 0f, false, false, 239.71f, 125f)
                close()
                moveTo(32f, 128f)
                horizontalLineToRelative(0f)
                lineTo(48.43f, 40f)
                lineTo(90.5f, 52.37f)
                close()
                moveToRelative(144f, 80f)
                horizontalLineTo(136f)
                verticalLineTo(195.31f)
                lineToRelative(13.66f, -13.65f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, -11.32f)
                lineTo(128f, 180.69f)
                lineToRelative(-10.34f, -10.35f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 11.32f)
                lineTo(120f, 195.31f)
                verticalLineTo(208f)
                horizontalLineTo(80f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, -24f)
                verticalLineTo(123.11f)
                lineTo(107.93f, 56f)
                horizontalLineToRelative(40.14f)
                lineTo(200f, 123.11f)
                verticalLineTo(184f)
                arcTo(24f, 24f, 0f, false, true, 176f, 208f)
                close()
                moveToRelative(48f, -80f)
                lineTo(165.5f, 52.37f)
                lineTo(207.57f, 40f)
                lineTo(224f, 128f)
                close()
                moveTo(104f, 140f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 104f, 140f)
                close()
                moveToRelative(72f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 176f, 140f)
                close()
            }
        }.build()
        return _Dog!!
    }

@Suppress("ObjectPropertyName")
private var _Dog: ImageVector? = null
