package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.FolderUser: ImageVector
    get() {
        if (_FolderUser != null) {
            return _FolderUser!!
        }
        _FolderUser = ImageVector.Builder(
            name = "FolderUser",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(231.73f, 221.94f)
                arcTo(8f, 8f, 0f, false, true, 224f, 232f)
                horizontalLineTo(160f)
                arcTo(8f, 8f, 0f, false, true, 152.27f, 222f)
                arcToRelative(40f, 40f, 0f, false, true, 17.11f, -23.33f)
                arcToRelative(32f, 32f, 0f, true, true, 45.24f, 0f)
                arcTo(40f, 40f, 0f, false, true, 231.73f, 221.94f)
                close()
                moveTo(232f, 88f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(88f)
                horizontalLineTo(40f)
                verticalLineTo(200f)
                horizontalLineToRelative(80.56f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(39.38f)
                arcTo(15.4f, 15.4f, 0f, false, true, 24f, 200.62f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, true, 40f, 40f)
                horizontalLineTo(92.69f)
                arcTo(15.86f, 15.86f, 0f, false, true, 104f, 44.69f)
                lineTo(131.31f, 72f)
                horizontalLineTo(216f)
                arcTo(16f, 16f, 0f, false, true, 232f, 88f)
                close()
                moveTo(108.69f, 72f)
                lineToRelative(-16f, -16f)
                horizontalLineTo(40f)
                verticalLineTo(72f)
                close()
            }
        }.build()
        return _FolderUser!!
    }

@Suppress("ObjectPropertyName")
private var _FolderUser: ImageVector? = null
