package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.NumberThree: ImageVector
    get() {
        if (_NumberThree != null) {
            return _NumberThree!!
        }
        _NumberThree = ImageVector.Builder(
            name = "NumberThree",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 40f)
                verticalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(56f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, true, 56f, 24f)
                horizontalLineTo(200f)
                arcTo(16f, 16f, 0f, false, true, 216f, 40f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(176f, 160f)
                arcToRelative(56f, 56f, 0f, false, true, -93.33f, 41.74f)
                arcToRelative(8f, 8f, 0f, true, true, 10.66f, -11.92f)
                arcTo(40f, 40f, 0f, true, false, 120f, 120f)
                arcToRelative(8f, 8f, 0f, false, true, -6.4f, -12.8f)
                lineTo(152f, 56f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, true, 6.4f, 12.8f)
                lineToRelative(-39.84f, 53.12f)
                arcTo(56.1f, 56.1f, 0f, false, true, 176f, 160f)
                close()
            }
        }.build()
        return _NumberThree!!
    }

@Suppress("ObjectPropertyName")
private var _NumberThree: ImageVector? = null
