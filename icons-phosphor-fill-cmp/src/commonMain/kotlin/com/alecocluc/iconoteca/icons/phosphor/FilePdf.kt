package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.FilePdf: ImageVector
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
                moveTo(48f, 120f)
                horizontalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, -2.34f, -5.66f)
                lineToRelative(-56f, -56f)
                arcTo(8f, 8f, 0f, false, false, 152f, 24f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 40f)
                verticalLineToRelative(72f)
                arcTo(8f, 8f, 0f, false, false, 48f, 120f)
                close()
                moveTo(152f, 44f)
                lineToRelative(44f, 44f)
                horizontalLineTo(152f)
                close()
                moveToRelative(72f, 108f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(192f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(192f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(32f)
                arcTo(8f, 8f, 0f, false, true, 224f, 152f)
                close()
                moveTo(64f, 144f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(8f)
                arcToRelative(28f, 28f, 0f, false, false, 0f, -56f)
                close()
                moveToRelative(0f, 40f)
                horizontalLineTo(56f)
                verticalLineTo(160f)
                horizontalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                close()
                moveToRelative(64f, -40f)
                horizontalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(16f)
                arcToRelative(36f, 36f, 0f, false, false, 0f, -72f)
                close()
                moveToRelative(0f, 56f)
                horizontalLineToRelative(-8f)
                verticalLineTo(160f)
                horizontalLineToRelative(8f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, 40f)
                close()
            }
        }.build()
        return _FilePdf!!
    }

@Suppress("ObjectPropertyName")
private var _FilePdf: ImageVector? = null
