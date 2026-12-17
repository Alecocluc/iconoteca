package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Cross: ImageVector
    get() {
        if (_Cross != null) {
            return _Cross!!
        }
        _Cross = ImageVector.Builder(
            name = "Cross",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 88f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(136f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(40f)
                arcTo(8f, 8f, 0f, false, true, 208f, 88f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 72f)
                horizontalLineTo(160f)
                verticalLineTo(32f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(112f)
                arcTo(16f, 16f, 0f, false, false, 96f, 32f)
                verticalLineTo(72f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 88f)
                verticalLineToRelative(32f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(96f)
                verticalLineToRelative(88f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(32f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(136f)
                horizontalLineToRelative(40f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(88f)
                arcTo(16f, 16f, 0f, false, false, 200f, 72f)
                close()
                moveToRelative(0f, 48f)
                horizontalLineTo(160f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineToRelative(88f)
                horizontalLineTo(112f)
                verticalLineTo(136f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(56f)
                verticalLineTo(88f)
                horizontalLineTo(96f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(32f)
                horizontalLineToRelative(32f)
                verticalLineTo(72f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(40f)
                close()
            }
        }.build()
        return _Cross!!
    }

@Suppress("ObjectPropertyName")
private var _Cross: ImageVector? = null
