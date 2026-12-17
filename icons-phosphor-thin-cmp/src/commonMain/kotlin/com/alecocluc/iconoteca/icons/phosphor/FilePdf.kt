package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FilePdf: ImageVector
    get() {
        if (_FilePdf != null) {
            return _FilePdf!!
        }
        _FilePdf = ImageVector.Builder(
            name = "FilePdf",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 152f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(188f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(188f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(32f)
                arcTo(4f, 4f, 0f, false, true, 220f, 152f)
                close()
                moveTo(88f, 172f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, 24f)
                horizontalLineTo(52f)
                verticalLineToRelative(12f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(64f)
                arcTo(24f, 24f, 0f, false, true, 88f, 172f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(52f)
                verticalLineToRelative(32f)
                horizontalLineTo(64f)
                arcTo(16f, 16f, 0f, false, false, 80f, 172f)
                close()
                moveToRelative(80f, 8f)
                arcToRelative(32f, 32f, 0f, false, true, -32f, 32f)
                horizontalLineTo(112f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(16f)
                arcTo(32f, 32f, 0f, false, true, 160f, 180f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(24f, 24f, 0f, false, false, -24f, -24f)
                horizontalLineTo(116f)
                verticalLineToRelative(48f)
                horizontalLineToRelative(12f)
                arcTo(24f, 24f, 0f, false, false, 152f, 180f)
                close()
                moveTo(44f, 112f)
                verticalLineTo(40f)
                arcTo(12f, 12f, 0f, false, true, 56f, 28f)
                horizontalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, true, 2.83f, 1.17f)
                lineToRelative(56f, 56f)
                arcTo(4f, 4f, 0f, false, true, 212f, 88f)
                verticalLineToRelative(24f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(92f)
                horizontalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(36f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(72f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveTo(156f, 84f)
                horizontalLineToRelative(42.34f)
                lineTo(156f, 41.65f)
                close()
            }
        }.build()
        return _FilePdf!!
    }

@Suppress("ObjectPropertyName")
private var _FilePdf: ImageVector? = null
