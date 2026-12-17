package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FilePdf: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 88f)
                horizontalLineTo(152f)
                verticalLineTo(32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 152f)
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
                moveTo(92f, 172f)
                arcToRelative(28f, 28f, 0f, false, true, -28f, 28f)
                horizontalLineTo(56f)
                verticalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(64f)
                arcTo(28f, 28f, 0f, false, true, 92f, 172f)
                close()
                moveToRelative(-16f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(56f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(8f)
                arcTo(12f, 12f, 0f, false, false, 76f, 172f)
                close()
                moveToRelative(88f, 8f)
                arcToRelative(36f, 36f, 0f, false, true, -36f, 36f)
                horizontalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(16f)
                arcTo(36f, 36f, 0f, false, true, 164f, 180f)
                close()
                moveToRelative(-16f, 0f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(40f)
                horizontalLineToRelative(8f)
                arcTo(20f, 20f, 0f, false, false, 148f, 180f)
                close()
                moveTo(40f, 112f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, true, 56f, 24f)
                horizontalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, true, 5.66f, 2.34f)
                lineToRelative(56f, 56f)
                arcTo(8f, 8f, 0f, false, true, 216f, 88f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(96f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(40f)
                horizontalLineTo(56f)
                verticalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveTo(160f, 80f)
                horizontalLineToRelative(28.69f)
                lineTo(160f, 51.31f)
                close()
            }
        }.build()
        return _FilePdf!!
    }

@Suppress("ObjectPropertyName")
private var _FilePdf: ImageVector? = null
