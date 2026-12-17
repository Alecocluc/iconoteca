package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Bus: ImageVector
    get() {
        if (_Bus != null) {
            return _Bus!!
        }
        _Bus = ImageVector.Builder(
            name = "Bus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(48f, 184f)
                horizontalLineTo(88f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                close()
                moveToRelative(120f, 24f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(184f)
                horizontalLineTo(168f)
                close()
                moveTo(48f, 72f)
                verticalLineToRelative(40f)
                horizontalLineTo(208f)
                verticalLineTo(72f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 32f)
                horizontalLineTo(72f)
                arcTo(32f, 32f, 0f, false, false, 40f, 64f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(80f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(192f)
                horizontalLineToRelative(64f)
                verticalLineToRelative(16f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(24f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(64f)
                arcTo(32f, 32f, 0f, false, false, 184f, 32f)
                close()
                moveTo(56f, 176f)
                verticalLineTo(120f)
                horizontalLineTo(200f)
                verticalLineToRelative(56f)
                close()
                moveToRelative(0f, -96f)
                horizontalLineTo(200f)
                verticalLineToRelative(24f)
                horizontalLineTo(56f)
                close()
                moveTo(72f, 48f)
                horizontalLineTo(184f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, true, 72f, 48f)
                close()
                moveToRelative(8f, 160f)
                horizontalLineTo(56f)
                verticalLineTo(192f)
                horizontalLineTo(80f)
                close()
                moveToRelative(96f, 0f)
                verticalLineTo(192f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(16f)
                close()
                moveToRelative(-72f, -60f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 104f, 148f)
                close()
                moveToRelative(72f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 176f, 148f)
                close()
                moveToRelative(72f, -68f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveTo(24f, 80f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
            }
        }.build()
        return _Bus!!
    }

@Suppress("ObjectPropertyName")
private var _Bus: ImageVector? = null
