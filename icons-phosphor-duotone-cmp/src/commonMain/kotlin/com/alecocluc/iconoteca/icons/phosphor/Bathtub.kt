package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Bathtub: ImageVector
    get() {
        if (_Bathtub != null) {
            return _Bathtub!!
        }
        _Bathtub = ImageVector.Builder(
            name = "Bathtub",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 112f)
                verticalLineToRelative(32f)
                arcToRelative(48f, 48f, 0f, false, true, -48f, 48f)
                horizontalLineTo(64f)
                arcToRelative(48f, 48f, 0f, false, true, -48f, -48f)
                verticalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(136f)
                verticalLineToRelative(40f)
                horizontalLineToRelative(64f)
                verticalLineTo(104f)
                horizontalLineToRelative(32f)
                arcTo(8f, 8f, 0f, false, true, 240f, 112f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 96f)
                horizontalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(136f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                horizontalLineTo(64f)
                verticalLineTo(52f)
                arcTo(12f, 12f, 0f, false, true, 76f, 40f)
                arcToRelative(12.44f, 12.44f, 0f, false, true, 12.16f, 9.59f)
                arcToRelative(8f, 8f, 0f, false, false, 15.68f, -3.18f)
                arcTo(28.32f, 28.32f, 0f, false, false, 76f, 24f)
                arcTo(28f, 28f, 0f, false, false, 48f, 52f)
                verticalLineTo(96f)
                horizontalLineTo(24f)
                arcTo(16f, 16f, 0f, false, false, 8f, 112f)
                verticalLineToRelative(32f)
                arcToRelative(56.06f, 56.06f, 0f, false, false, 56f, 56f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(200f)
                horizontalLineToRelative(96f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(200f)
                arcToRelative(56.06f, 56.06f, 0f, false, false, 56f, -56f)
                verticalLineTo(112f)
                arcTo(16f, 16f, 0f, false, false, 232f, 96f)
                close()
                moveToRelative(-40f, 8f)
                verticalLineToRelative(32f)
                horizontalLineTo(144f)
                verticalLineTo(104f)
                close()
                moveToRelative(40f, 40f)
                arcToRelative(40f, 40f, 0f, false, true, -40f, 40f)
                horizontalLineTo(64f)
                arcToRelative(40f, 40f, 0f, false, true, -40f, -40f)
                verticalLineTo(112f)
                horizontalLineTo(128f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(112f)
                horizontalLineToRelative(24f)
                close()
            }
        }.build()
        return _Bathtub!!
    }

@Suppress("ObjectPropertyName")
private var _Bathtub: ImageVector? = null
