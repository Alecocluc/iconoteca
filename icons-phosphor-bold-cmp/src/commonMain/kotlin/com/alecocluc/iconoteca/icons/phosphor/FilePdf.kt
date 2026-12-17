package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FilePdf: ImageVector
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
                moveTo(200f, 164f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(200f)
                verticalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                close()
                moveTo(92f, 172f)
                arcToRelative(32f, 32f, 0f, false, true, -32f, 32f)
                horizontalLineTo(56f)
                verticalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineTo(60f)
                arcTo(32f, 32f, 0f, false, true, 92f, 172f)
                close()
                moveToRelative(-24f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(56f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(4f)
                arcTo(8f, 8f, 0f, false, false, 68f, 172f)
                close()
                moveToRelative(100f, 8f)
                arcToRelative(40f, 40f, 0f, false, true, -40f, 40f)
                horizontalLineTo(112f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(16f)
                arcTo(40f, 40f, 0f, false, true, 168f, 180f)
                close()
                moveToRelative(-24f, 0f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(32f)
                horizontalLineToRelative(4f)
                arcTo(16f, 16f, 0f, false, false, 144f, 180f)
                close()
                moveTo(36f, 108f)
                verticalLineTo(40f)
                arcTo(20f, 20f, 0f, false, true, 56f, 20f)
                horizontalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, true, 8.49f, 3.52f)
                lineToRelative(56f, 56f)
                arcTo(12f, 12f, 0f, false, true, 220f, 88f)
                verticalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineToRelative(-4f)
                horizontalLineTo(148f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(44f)
                horizontalLineTo(60f)
                verticalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
                moveTo(160f, 57f)
                verticalLineTo(80f)
                horizontalLineToRelative(23f)
                close()
            }
        }.build()
        return _FilePdf!!
    }

@Suppress("ObjectPropertyName")
private var _FilePdf: ImageVector? = null
