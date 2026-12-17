package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.LockKeyOpen: ImageVector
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
            ) {
                moveTo(208f, 84f)
                horizontalLineTo(92f)
                verticalLineTo(56f)
                arcToRelative(36f, 36f, 0f, false, true, 36f, -36f)
                curveToRelative(17.24f, 0f, 32.75f, 12.38f, 36.08f, 28.8f)
                arcToRelative(4f, 4f, 0f, true, false, 7.84f, -1.6f)
                curveTo(167.78f, 26.81f, 149.31f, 12f, 128f, 12f)
                arcTo(44.05f, 44.05f, 0f, false, false, 84f, 56f)
                verticalLineTo(84f)
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 36f, 96f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(96f)
                arcTo(12f, 12f, 0f, false, false, 208f, 84f)
                close()
                moveToRelative(4f, 124f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveToRelative(-84f, -92f)
                arcToRelative(24f, 24f, 0f, false, false, -4f, 47.66f)
                verticalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(163.66f)
                arcTo(24f, 24f, 0f, false, false, 128f, 116f)
                close()
                moveToRelative(0f, 40f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 128f, 156f)
                close()
            }
        }.build()
        return _LockKeyOpen!!
    }

@Suppress("ObjectPropertyName")
private var _LockKeyOpen: ImageVector? = null
