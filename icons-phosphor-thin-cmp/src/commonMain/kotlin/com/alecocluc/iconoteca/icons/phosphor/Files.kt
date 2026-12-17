package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Files: ImageVector
    get() {
        if (_Files != null) {
            return _Files!!
        }
        _Files = ImageVector.Builder(
            name = "Files",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(210.83f, 69.17f)
                lineToRelative(-40f, -40f)
                arcTo(4f, 4f, 0f, false, false, 168f, 28f)
                horizontalLineTo(88f)
                arcTo(12f, 12f, 0f, false, false, 76f, 40f)
                verticalLineTo(60f)
                horizontalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 44f, 72f)
                verticalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(168f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(196f)
                horizontalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(72f)
                arcTo(4f, 4f, 0f, false, false, 210.83f, 69.17f)
                close()
                moveTo(172f, 216f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(78.34f)
                lineTo(172f, 105.66f)
                close()
                moveToRelative(32f, -32f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(180f)
                verticalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, false, -1.17f, -2.83f)
                lineToRelative(-40f, -40f)
                arcTo(4f, 4f, 0f, false, false, 136f, 60f)
                horizontalLineTo(84f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(78.34f)
                lineTo(204f, 73.66f)
                close()
                moveToRelative(-64f, -32f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(48f)
                arcTo(4f, 4f, 0f, false, true, 140f, 152f)
                close()
                moveToRelative(0f, 32f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(48f)
                arcTo(4f, 4f, 0f, false, true, 140f, 184f)
                close()
            }
        }.build()
        return _Files!!
    }

@Suppress("ObjectPropertyName")
private var _Files: ImageVector? = null
