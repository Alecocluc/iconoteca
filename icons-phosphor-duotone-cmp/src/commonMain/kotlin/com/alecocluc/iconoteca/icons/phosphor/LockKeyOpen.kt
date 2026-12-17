package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.LockKeyOpen: ImageVector
    get() {
        if (_LockKeyOpen != null) {
            return _LockKeyOpen!!
        }
        _LockKeyOpen = ImageVector.Builder(
            name = "LockKeyOpen",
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
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(96f)
                arcTo(8f, 8f, 0f, false, false, 208f, 88f)
                close()
                moveToRelative(-80f, 72f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 128f, 160f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 80f)
                horizontalLineTo(96f)
                verticalLineTo(56f)
                arcToRelative(32f, 32f, 0f, false, true, 32f, -32f)
                curveToRelative(15.37f, 0f, 29.2f, 11f, 32.16f, 25.59f)
                arcToRelative(8f, 8f, 0f, false, false, 15.68f, -3.18f)
                curveTo(171.32f, 24.15f, 151.2f, 8f, 128f, 8f)
                arcTo(48.05f, 48.05f, 0f, false, false, 80f, 56f)
                verticalLineTo(80f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 96f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(96f)
                arcTo(16f, 16f, 0f, false, false, 208f, 80f)
                close()
                moveToRelative(0f, 128f)
                horizontalLineTo(48f)
                verticalLineTo(96f)
                horizontalLineTo(208f)
                verticalLineTo(208f)
                close()
                moveToRelative(-80f, -96f)
                arcToRelative(28f, 28f, 0f, false, false, -8f, 54.83f)
                verticalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(166.83f)
                arcTo(28f, 28f, 0f, false, false, 128f, 112f)
                close()
                moveToRelative(0f, 40f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 128f, 152f)
                close()
            }
        }.build()
        return _LockKeyOpen!!
    }

@Suppress("ObjectPropertyName")
private var _LockKeyOpen: ImageVector? = null
