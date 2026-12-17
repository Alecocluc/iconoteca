package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArchiveTray: ImageVector
    get() {
        if (_ArchiveTray != null) {
            return _ArchiveTray!!
        }
        _ArchiveTray = ImageVector.Builder(
            name = "ArchiveTray",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 36f)
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 36f, 48f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 208f, 36f)
                close()
                moveTo(48f, 44f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(156f)
                horizontalLineTo(179.31f)
                arcToRelative(12f, 12f, 0f, false, false, -8.48f, 3.51f)
                lineToRelative(-19.32f, 19.32f)
                arcToRelative(4f, 4f, 0f, false, true, -2.82f, 1.17f)
                horizontalLineTo(107.31f)
                arcToRelative(4f, 4f, 0f, false, true, -2.82f, -1.17f)
                lineTo(85.17f, 159.51f)
                arcTo(12f, 12f, 0f, false, false, 76.69f, 156f)
                horizontalLineTo(44f)
                verticalLineTo(48f)
                arcTo(4f, 4f, 0f, false, true, 48f, 44f)
                close()
                moveTo(208f, 212f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(164f)
                horizontalLineTo(76.69f)
                arcToRelative(4f, 4f, 0f, false, true, 2.82f, 1.17f)
                lineToRelative(19.32f, 19.32f)
                arcToRelative(12f, 12f, 0f, false, false, 8.48f, 3.51f)
                horizontalLineToRelative(41.38f)
                arcToRelative(12f, 12f, 0f, false, false, 8.48f, -3.51f)
                lineToRelative(19.32f, -19.32f)
                arcToRelative(4f, 4f, 0f, false, true, 2.82f, -1.17f)
                horizontalLineTo(212f)
                verticalLineToRelative(44f)
                arcTo(4f, 4f, 0f, false, true, 208f, 212f)
                close()
                moveTo(93.17f, 122.83f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineTo(124f, 142.34f)
                verticalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(70.34f)
                lineToRelative(25.17f, -25.17f)
                arcToRelative(4f, 4f, 0f, true, true, 5.66f, 5.66f)
                lineToRelative(-32f, 32f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                close()
            }
        }.build()
        return _ArchiveTray!!
    }

@Suppress("ObjectPropertyName")
private var _ArchiveTray: ImageVector? = null
