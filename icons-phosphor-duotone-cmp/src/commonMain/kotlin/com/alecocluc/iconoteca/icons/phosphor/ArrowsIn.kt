package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowsIn: ImageVector
    get() {
        if (_ArrowsIn != null) {
            return _ArrowsIn!!
        }
        _ArrowsIn = ImageVector.Builder(
            name = "ArrowsIn",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(192f, 104f)
                horizontalLineTo(152f)
                verticalLineTo(64f)
                close()
                moveToRelative(-88f, 88f)
                verticalLineTo(152f)
                horizontalLineTo(64f)
                close()
                moveToRelative(48f, 0f)
                lineToRelative(40f, -40f)
                horizontalLineTo(152f)
                close()
                moveToRelative(-48f, -88f)
                verticalLineTo(64f)
                lineTo(64f, 104f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(152f, 112f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -13.66f)
                lineTo(183.31f, 84f)
                lineToRelative(30.35f, -30.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, -11.32f)
                lineTo(172f, 72.69f)
                lineTo(157.66f, 58.34f)
                arcTo(8f, 8f, 0f, false, false, 144f, 64f)
                verticalLineToRelative(40f)
                arcTo(8f, 8f, 0f, false, false, 152f, 112f)
                close()
                moveToRelative(8f, -28.69f)
                lineTo(172.69f, 96f)
                horizontalLineTo(160f)
                close()
                moveTo(104f, 144f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 13.66f)
                lineTo(72.69f, 172f)
                lineTo(42.34f, 202.34f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineTo(84f, 183.31f)
                lineToRelative(14.34f, 14.35f)
                arcTo(8f, 8f, 0f, false, false, 112f, 192f)
                verticalLineTo(152f)
                arcTo(8f, 8f, 0f, false, false, 104f, 144f)
                close()
                moveToRelative(-8f, 28.69f)
                lineTo(83.31f, 160f)
                horizontalLineTo(96f)
                close()
                moveToRelative(87.31f, -0.69f)
                lineToRelative(14.35f, -14.34f)
                arcTo(8f, 8f, 0f, false, false, 192f, 144f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 13.66f, 5.66f)
                lineTo(172f, 183.31f)
                lineToRelative(30.34f, 30.35f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                close()
                moveToRelative(-23.31f, 0.69f)
                verticalLineTo(160f)
                horizontalLineToRelative(12.69f)
                close()
                moveTo(107.06f, 56.61f)
                arcToRelative(8f, 8f, 0f, false, false, -8.72f, 1.73f)
                lineTo(84f, 72.69f)
                lineTo(53.66f, 42.34f)
                arcTo(8f, 8f, 0f, false, false, 42.34f, 53.66f)
                lineTo(72.69f, 84f)
                lineTo(58.34f, 98.34f)
                arcTo(8f, 8f, 0f, false, false, 64f, 112f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(64f)
                arcTo(8f, 8f, 0f, false, false, 107.06f, 56.61f)
                close()
                moveTo(96f, 96f)
                horizontalLineTo(83.31f)
                lineTo(96f, 83.31f)
                close()
            }
        }.build()
        return _ArrowsIn!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsIn: ImageVector? = null
