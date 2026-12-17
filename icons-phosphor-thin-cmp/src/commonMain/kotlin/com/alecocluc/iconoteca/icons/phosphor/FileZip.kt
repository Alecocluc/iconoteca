package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FileZip: ImageVector
    get() {
        if (_FileZip != null) {
            return _FileZip!!
        }
        _FileZip = ImageVector.Builder(
            name = "FileZip",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 148f)
                horizontalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(56f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(196f)
                horizontalLineToRelative(12f)
                arcToRelative(24f, 24f, 0f, false, false, 0f, -48f)
                close()
                moveToRelative(0f, 40f)
                horizontalLineTo(172f)
                verticalLineTo(156f)
                horizontalLineToRelative(12f)
                arcToRelative(16f, 16f, 0f, false, true, 0f, 32f)
                close()
                moveToRelative(-52f, -36f)
                verticalLineToRelative(56f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(-40.53f, 2f)
                lineTo(62.89f, 204f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, -3.47f, -6f)
                lineToRelative(28.58f, -50f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, 3.47f, 6f)
                close()
                moveTo(210.83f, 85.17f)
                lineToRelative(-56f, -56f)
                arcTo(4f, 4f, 0f, false, false, 152f, 28f)
                horizontalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 44f, 40f)
                verticalLineToRelative(72f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(92f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(52f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(88f)
                arcTo(4f, 4f, 0f, false, false, 210.83f, 85.17f)
                close()
                moveTo(156f, 84f)
                verticalLineTo(41.65f)
                lineTo(198.34f, 84f)
                close()
            }
        }.build()
        return _FileZip!!
    }

@Suppress("ObjectPropertyName")
private var _FileZip: ImageVector? = null
