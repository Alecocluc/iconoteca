package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FolderNotchMinus: ImageVector
    get() {
        if (_FolderNotchMinus != null) {
            return _FolderNotchMinus!!
        }
        _FolderNotchMinus = ImageVector.Builder(
            name = "FolderNotchMinus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 74f)
                horizontalLineTo(130f)
                lineTo(101.73f, 52.8f)
                arcToRelative(14f, 14f, 0f, false, false, -8.4f, -2.8f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 64f)
                verticalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(88f)
                arcTo(14f, 14f, 0f, false, false, 216f, 74f)
                close()
                moveTo(38f, 64f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(93.33f)
                arcToRelative(2f, 2f, 0f, false, true, 1.2f, 0.4f)
                lineTo(118f, 80f)
                lineTo(94.53f, 97.6f)
                arcToRelative(2f, 2f, 0f, false, true, -1.2f, 0.4f)
                horizontalLineTo(38f)
                close()
                moveTo(218f, 200f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(110f)
                horizontalLineTo(93.33f)
                arcToRelative(14f, 14f, 0f, false, false, 8.4f, -2.8f)
                lineTo(130f, 86f)
                horizontalLineToRelative(86f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveToRelative(-60f, -48f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(48f)
                arcTo(6f, 6f, 0f, false, true, 158f, 152f)
                close()
            }
        }.build()
        return _FolderNotchMinus!!
    }

@Suppress("ObjectPropertyName")
private var _FolderNotchMinus: ImageVector? = null
