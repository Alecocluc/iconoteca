package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.SunDim: ImageVector
    get() {
        if (_SunDim != null) {
            return _SunDim!!
        }
        _SunDim = ImageVector.Builder(
            name = "SunDim",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(184f, 128f)
                arcToRelative(56f, 56f, 0f, true, true, -56f, -56f)
                arcTo(56f, 56f, 0f, false, true, 184f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 40f)
                verticalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(72f, 88f)
                arcToRelative(64f, 64f, 0f, true, true, -64f, -64f)
                arcTo(64.07f, 64.07f, 0f, false, true, 192f, 128f)
                close()
                moveToRelative(-16f, 0f)
                arcToRelative(48f, 48f, 0f, true, false, -48f, 48f)
                arcTo(48.05f, 48.05f, 0f, false, false, 176f, 128f)
                close()
                moveTo(58.34f, 69.66f)
                arcTo(8f, 8f, 0f, false, false, 69.66f, 58.34f)
                lineToRelative(-8f, -8f)
                arcTo(8f, 8f, 0f, false, false, 50.34f, 61.66f)
                close()
                moveToRelative(0f, 116.68f)
                lineToRelative(-8f, 8f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineToRelative(8f, -8f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, -11.32f)
                close()
                moveTo(192f, 72f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -2.34f)
                lineToRelative(8f, -8f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, -11.32f)
                lineToRelative(-8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 192f, 72f)
                close()
                moveToRelative(5.66f, 114.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 11.32f)
                lineToRelative(8f, 8f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                close()
                moveTo(40f, 120f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(88f, 88f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineToRelative(-8f)
                arcTo(8f, 8f, 0f, false, false, 128f, 208f)
                close()
                moveToRelative(96f, -88f)
                horizontalLineToRelative(-8f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
            }
        }.build()
        return _SunDim!!
    }

@Suppress("ObjectPropertyName")
private var _SunDim: ImageVector? = null
