package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FileZip: ImageVector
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
                moveTo(184f, 144f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(8f)
                arcToRelative(28f, 28f, 0f, false, false, 0f, -56f)
                close()
                moveToRelative(0f, 40f)
                horizontalLineToRelative(-8f)
                verticalLineTo(160f)
                horizontalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                close()
                moveToRelative(-48f, -32f)
                verticalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveTo(96f, 208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, -7f, -12f)
                lineToRelative(25.16f, -44f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 7f, 12f)
                lineTo(69.79f, 200f)
                horizontalLineTo(88f)
                arcTo(8f, 8f, 0f, false, true, 96f, 208f)
                close()
                moveTo(213.66f, 82.34f)
                lineToRelative(-56f, -56f)
                arcTo(8f, 8f, 0f, false, false, 152f, 24f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 40f)
                verticalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(40f)
                horizontalLineToRelative(88f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(88f)
                arcTo(8f, 8f, 0f, false, false, 213.66f, 82.34f)
                close()
                moveTo(160f, 80f)
                verticalLineTo(51.31f)
                lineTo(188.69f, 80f)
                close()
            }
        }.build()
        return _FileZip!!
    }

@Suppress("ObjectPropertyName")
private var _FileZip: ImageVector? = null
