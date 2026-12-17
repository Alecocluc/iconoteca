package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Feather: ImageVector
    get() {
        if (_Feather != null) {
            return _Feather!!
        }
        _Feather = ImageVector.Builder(
            name = "Feather",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(215.8f, 119.6f)
                lineToRelative(-69.26f, 70.06f)
                arcToRelative(8f, 8f, 0f, false, true, -5.65f, 2.34f)
                horizontalLineTo(64.2f)
                verticalLineTo(115.31f)
                arcToRelative(8f, 8f, 0f, false, true, 2.34f, -5.65f)
                lineTo(112.2f, 64.52f)
                verticalLineTo(144f)
                lineToRelative(24f, -24f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(221.28f, 34.75f)
                arcToRelative(64f, 64f, 0f, false, false, -90.49f, 0f)
                lineTo(60.69f, 104f)
                arcTo(15.9f, 15.9f, 0f, false, false, 56f, 115.31f)
                verticalLineToRelative(73.38f)
                lineTo(26.34f, 218.34f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineTo(67.32f, 200f)
                horizontalLineTo(140.7f)
                arcTo(15.92f, 15.92f, 0f, false, false, 152f, 195.32f)
                lineToRelative(0f, 0f)
                lineToRelative(69.23f, -70f)
                arcTo(64f, 64f, 0f, false, false, 221.28f, 34.75f)
                close()
                moveTo(142.07f, 46.06f)
                arcTo(48f, 48f, 0f, false, true, 211.79f, 112f)
                horizontalLineTo(155.33f)
                lineToRelative(34.35f, -34.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, -11.32f)
                lineTo(120f, 124.69f)
                verticalLineTo(67.87f)
                close()
                moveTo(72f, 115.35f)
                lineToRelative(32f, -31.67f)
                verticalLineToRelative(57f)
                lineToRelative(-32f, 32f)
                close()
                moveTo(140.7f, 184f)
                horizontalLineTo(83.32f)
                lineToRelative(56f, -56f)
                horizontalLineToRelative(56.74f)
                close()
            }
        }.build()
        return _Feather!!
    }

@Suppress("ObjectPropertyName")
private var _Feather: ImageVector? = null
