package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FileZip: ImageVector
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
                moveTo(184f, 146f)
                horizontalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(56f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(198f)
                horizontalLineToRelative(10f)
                arcToRelative(26f, 26f, 0f, false, false, 0f, -52f)
                close()
                moveToRelative(0f, 40f)
                horizontalLineTo(174f)
                verticalLineTo(158f)
                horizontalLineToRelative(10f)
                arcToRelative(14f, 14f, 0f, false, true, 0f, 28f)
                close()
                moveToRelative(-50f, -34f)
                verticalLineToRelative(56f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveTo(94f, 208f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, true, -5.21f, -9f)
                lineToRelative(26.87f, -47f)
                horizontalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, true, 5.21f, 9f)
                lineTo(66.34f, 202f)
                horizontalLineTo(88f)
                arcTo(6f, 6f, 0f, false, true, 94f, 208f)
                close()
                moveTo(212.24f, 83.76f)
                lineToRelative(-56f, -56f)
                arcTo(6f, 6f, 0f, false, false, 152f, 26f)
                horizontalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 42f, 40f)
                verticalLineToRelative(72f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(90f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(50f)
                verticalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(88f)
                arcTo(6f, 6f, 0f, false, false, 212.24f, 83.76f)
                close()
                moveTo(158f, 82f)
                verticalLineTo(46.48f)
                lineTo(193.52f, 82f)
                close()
            }
        }.build()
        return _FileZip!!
    }

@Suppress("ObjectPropertyName")
private var _FileZip: ImageVector? = null
