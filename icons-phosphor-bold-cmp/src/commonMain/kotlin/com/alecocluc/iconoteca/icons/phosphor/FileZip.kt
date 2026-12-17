package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FileZip: ImageVector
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
                moveTo(188f, 140f)
                horizontalLineTo(172f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(56f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(4f)
                arcToRelative(32f, 32f, 0f, false, false, 0f, -64f)
                close()
                moveToRelative(0f, 40f)
                horizontalLineToRelative(-4f)
                verticalLineTo(164f)
                horizontalLineToRelative(4f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
                moveToRelative(-48f, -28f)
                verticalLineToRelative(56f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveTo(96f, 208f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(52f)
                arcToRelative(12f, 12f, 0f, false, true, -10.42f, -17.95f)
                lineTo(63.32f, 164f)
                horizontalLineTo(52f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(84f)
                arcTo(12f, 12f, 0f, false, true, 94.42f, 158f)
                lineTo(72.68f, 196f)
                horizontalLineTo(84f)
                arcTo(12f, 12f, 0f, false, true, 96f, 208f)
                close()
                moveTo(216.49f, 79.52f)
                lineToRelative(-56f, -56f)
                arcTo(12f, 12f, 0f, false, false, 152f, 20f)
                horizontalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 36f, 40f)
                verticalLineToRelative(68f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(44f)
                horizontalLineToRelative(76f)
                verticalLineTo(92f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(88f)
                arcTo(12f, 12f, 0f, false, false, 216.49f, 79.52f)
                close()
                moveTo(160f, 80f)
                verticalLineTo(57f)
                lineToRelative(23f, 23f)
                close()
            }
        }.build()
        return _FileZip!!
    }

@Suppress("ObjectPropertyName")
private var _FileZip: ImageVector? = null
