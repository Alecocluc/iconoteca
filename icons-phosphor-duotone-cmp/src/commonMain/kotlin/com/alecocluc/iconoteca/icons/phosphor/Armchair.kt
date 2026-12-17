package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Armchair: ImageVector
    get() {
        if (_Armchair != null) {
            return _Armchair!!
        }
        _Armchair = ImageVector.Builder(
            name = "Armchair",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 128f)
                arcToRelative(32f, 32f, 0f, false, true, -32f, 32f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(160f)
                arcToRelative(32f, 32f, 0f, false, true, 0f, -64f)
                verticalLineTo(72f)
                arcTo(32f, 32f, 0f, false, true, 80f, 40f)
                horizontalLineToRelative(96f)
                arcToRelative(32f, 32f, 0f, false, true, 32f, 32f)
                verticalLineTo(96f)
                arcTo(32f, 32f, 0f, false, true, 240f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 88.8f)
                verticalLineTo(72f)
                arcToRelative(40f, 40f, 0f, false, false, -40f, -40f)
                horizontalLineTo(80f)
                arcTo(40f, 40f, 0f, false, false, 40f, 72f)
                verticalLineTo(88.8f)
                arcToRelative(40f, 40f, 0f, false, false, 0f, 78.4f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(167.2f)
                arcToRelative(40f, 40f, 0f, false, false, 0f, -78.4f)
                close()
                moveTo(80f, 48f)
                horizontalLineToRelative(96f)
                arcToRelative(24f, 24f, 0f, false, true, 24f, 24f)
                verticalLineTo(88.8f)
                arcTo(40.07f, 40.07f, 0f, false, false, 168f, 128f)
                horizontalLineTo(88f)
                arcTo(40.07f, 40.07f, 0f, false, false, 56f, 88.8f)
                verticalLineTo(72f)
                arcTo(24f, 24f, 0f, false, true, 80f, 48f)
                close()
                moveTo(208.39f, 152f)
                horizontalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(40f)
                horizontalLineTo(56f)
                verticalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineToRelative(-0.39f)
                arcTo(24f, 24f, 0f, true, true, 72f, 128f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(144f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(128f)
                arcToRelative(24f, 24f, 0f, true, true, 24.39f, 24f)
                close()
            }
        }.build()
        return _Armchair!!
    }

@Suppress("ObjectPropertyName")
private var _Armchair: ImageVector? = null
