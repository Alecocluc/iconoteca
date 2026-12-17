package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Folder: ImageVector
    get() {
        if (_Folder != null) {
            return _Folder!!
        }
        _Folder = ImageVector.Builder(
            name = "Folder",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 80f)
                horizontalLineTo(32f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(92.69f)
                arcToRelative(8f, 8f, 0f, false, true, 5.65f, 2.34f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 72f)
                horizontalLineTo(131.31f)
                lineTo(104f, 44.69f)
                arcTo(15.86f, 15.86f, 0f, false, false, 92.69f, 40f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 56f)
                verticalLineTo(200.62f)
                arcTo(15.4f, 15.4f, 0f, false, false, 39.38f, 216f)
                horizontalLineTo(216.89f)
                arcTo(15.13f, 15.13f, 0f, false, false, 232f, 200.89f)
                verticalLineTo(88f)
                arcTo(16f, 16f, 0f, false, false, 216f, 72f)
                close()
                moveTo(92.69f, 56f)
                lineToRelative(16f, 16f)
                horizontalLineTo(40f)
                verticalLineTo(56f)
                close()
                moveTo(216f, 200f)
                horizontalLineTo(40f)
                verticalLineTo(88f)
                horizontalLineTo(216f)
                close()
            }
        }.build()
        return _Folder!!
    }

@Suppress("ObjectPropertyName")
private var _Folder: ImageVector? = null
