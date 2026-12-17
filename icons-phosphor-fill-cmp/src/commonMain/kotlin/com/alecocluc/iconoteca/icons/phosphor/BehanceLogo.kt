package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.BehanceLogo: ImageVector
    get() {
        if (_BehanceLogo != null) {
            return _BehanceLogo!!
        }
        _BehanceLogo = ImageVector.Builder(
            name = "BehanceLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(92f, 120f)
                horizontalLineTo(64f)
                verticalLineTo(96f)
                horizontalLineTo(92f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                close()
                moveToRelative(4f, 16f)
                horizontalLineTo(64f)
                verticalLineToRelative(32f)
                horizontalLineTo(96f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, -32f)
                close()
                moveToRelative(80f, -16f)
                arcToRelative(24f, 24f, 0f, false, false, -22.62f, 16f)
                horizontalLineToRelative(45.24f)
                arcTo(24f, 24f, 0f, false, false, 176f, 120f)
                close()
                moveToRelative(64f, -64f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(32f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, true, 32f, 40f)
                horizontalLineTo(224f)
                arcTo(16f, 16f, 0f, false, true, 240f, 56f)
                close()
                moveTo(144f, 88f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(152f)
                arcTo(8f, 8f, 0f, false, false, 144f, 88f)
                close()
                moveToRelative(-16f, 64f)
                arcToRelative(32f, 32f, 0f, false, false, -14.13f, -26.53f)
                arcTo(28f, 28f, 0f, false, false, 92f, 80f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(96f)
                arcTo(32f, 32f, 0f, false, false, 128f, 152f)
                close()
                moveToRelative(88f, -8f)
                arcToRelative(40f, 40f, 0f, true, false, -13.54f, 30f)
                arcToRelative(8f, 8f, 0f, false, false, -10.59f, -12f)
                arcToRelative(24f, 24f, 0f, false, true, -38.49f, -10f)
                horizontalLineTo(208f)
                arcTo(8f, 8f, 0f, false, false, 216f, 144f)
                close()
            }
        }.build()
        return _BehanceLogo!!
    }

@Suppress("ObjectPropertyName")
private var _BehanceLogo: ImageVector? = null
