package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FinnTheHuman: ImageVector
    get() {
        if (_FinnTheHuman != null) {
            return _FinnTheHuman!!
        }
        _FinnTheHuman = ImageVector.Builder(
            name = "FinnTheHuman",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 40f)
                arcToRelative(24f, 24f, 0f, false, false, -24f, 24f)
                horizontalLineTo(72f)
                arcToRelative(24f, 24f, 0f, false, false, -48f, 0f)
                verticalLineToRelative(80f)
                arcToRelative(64f, 64f, 0f, false, false, 64f, 64f)
                horizontalLineToRelative(80f)
                arcToRelative(64f, 64f, 0f, false, false, 64f, -64f)
                verticalLineTo(64f)
                arcTo(24f, 24f, 0f, false, false, 208f, 40f)
                close()
                moveToRelative(-8f, 104f)
                arcToRelative(32f, 32f, 0f, false, true, -32f, 32f)
                horizontalLineTo(88f)
                arcToRelative(32f, 32f, 0f, false, true, -32f, -32f)
                verticalLineToRelative(-8f)
                arcToRelative(32f, 32f, 0f, false, true, 32f, -32f)
                horizontalLineToRelative(80f)
                arcToRelative(32f, 32f, 0f, false, true, 32f, 32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(168f, 96f)
                horizontalLineTo(88f)
                arcToRelative(40f, 40f, 0f, false, false, -40f, 40f)
                verticalLineToRelative(8f)
                arcToRelative(40f, 40f, 0f, false, false, 40f, 40f)
                horizontalLineToRelative(80f)
                arcToRelative(40f, 40f, 0f, false, false, 40f, -40f)
                verticalLineToRelative(-8f)
                arcTo(40f, 40f, 0f, false, false, 168f, 96f)
                close()
                moveToRelative(24f, 48f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, 24f)
                horizontalLineTo(88f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, -24f)
                verticalLineToRelative(-8f)
                arcToRelative(24f, 24f, 0f, false, true, 24f, -24f)
                horizontalLineToRelative(80f)
                arcToRelative(24f, 24f, 0f, false, true, 24f, 24f)
                close()
                moveTo(208f, 32f)
                arcToRelative(32.06f, 32.06f, 0f, false, false, -31f, 24f)
                horizontalLineTo(79f)
                arcToRelative(32f, 32f, 0f, false, false, -63f, 8f)
                verticalLineToRelative(80f)
                arcToRelative(72.08f, 72.08f, 0f, false, false, 72f, 72f)
                horizontalLineToRelative(80f)
                arcToRelative(72.08f, 72.08f, 0f, false, false, 72f, -72f)
                verticalLineTo(64f)
                arcTo(32f, 32f, 0f, false, false, 208f, 32f)
                close()
                moveToRelative(16f, 112f)
                arcToRelative(56.06f, 56.06f, 0f, false, true, -56f, 56f)
                horizontalLineTo(88f)
                arcToRelative(56.06f, 56.06f, 0f, false, true, -56f, -56f)
                verticalLineTo(64f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                close()
                moveToRelative(-120f, -4f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 104f, 140f)
                close()
                moveToRelative(72f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 176f, 140f)
                close()
            }
        }.build()
        return _FinnTheHuman!!
    }

@Suppress("ObjectPropertyName")
private var _FinnTheHuman: ImageVector? = null
