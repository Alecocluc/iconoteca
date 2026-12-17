package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Bus: ImageVector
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
            ) {
                moveTo(184f, 36f)
                horizontalLineTo(72f)
                arcTo(28f, 28f, 0f, false, false, 44f, 64f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(188f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(24f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(64f)
                arcTo(28f, 28f, 0f, false, false, 184f, 36f)
                close()
                moveTo(52f, 180f)
                verticalLineTo(116f)
                horizontalLineTo(204f)
                verticalLineToRelative(64f)
                close()
                moveToRelative(152f, -72f)
                horizontalLineTo(52f)
                verticalLineTo(76f)
                horizontalLineTo(204f)
                close()
                moveTo(84f, 208f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(188f)
                horizontalLineTo(84f)
                close()
                moveToRelative(116f, 4f)
                horizontalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(188f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(20f)
                arcTo(4f, 4f, 0f, false, true, 200f, 212f)
                close()
                moveToRelative(4f, -144f)
                horizontalLineTo(52f)
                verticalLineTo(64f)
                arcTo(20f, 20f, 0f, false, true, 72f, 44f)
                horizontalLineTo(184f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20f)
                close()
                moveTo(100f, 148f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 100f, 148f)
                close()
                moveToRelative(72f, 0f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 172f, 148f)
                close()
                moveToRelative(72f, -68f)
                verticalLineToRelative(24f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveTo(20f, 80f)
                verticalLineToRelative(24f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
            }
        }.build()
        return _Bus!!
    }

@Suppress("ObjectPropertyName")
private var _Bus: ImageVector? = null
