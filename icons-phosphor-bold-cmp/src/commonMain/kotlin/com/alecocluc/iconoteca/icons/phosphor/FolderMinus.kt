package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FolderMinus: ImageVector
    get() {
        if (_FolderMinus != null) {
            return _FolderMinus!!
        }
        _FolderMinus = ImageVector.Builder(
            name = "FolderMinus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(92f, 144f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(104f)
                arcTo(12f, 12f, 0f, false, true, 92f, 144f)
                close()
                moveTo(236f, 88f)
                verticalLineTo(200.89f)
                arcTo(19.13f, 19.13f, 0f, false, true, 216.89f, 220f)
                horizontalLineTo(39.38f)
                arcTo(19.41f, 19.41f, 0f, false, true, 20f, 200.62f)
                verticalLineTo(52f)
                arcTo(20f, 20f, 0f, false, true, 40f, 32f)
                horizontalLineTo(92.41f)
                arcToRelative(20f, 20f, 0f, false, true, 15f, 6.71f)
                lineToRelative(26f, 29.29f)
                horizontalLineTo(216f)
                arcTo(20f, 20f, 0f, false, true, 236f, 88f)
                close()
                moveTo(44f, 68f)
                horizontalLineToRelative(57.28f)
                lineTo(90.61f, 56f)
                horizontalLineTo(44f)
                close()
                moveTo(212f, 92f)
                horizontalLineTo(44f)
                verticalLineTo(196f)
                horizontalLineTo(212f)
                close()
            }
        }.build()
        return _FolderMinus!!
    }

@Suppress("ObjectPropertyName")
private var _FolderMinus: ImageVector? = null
