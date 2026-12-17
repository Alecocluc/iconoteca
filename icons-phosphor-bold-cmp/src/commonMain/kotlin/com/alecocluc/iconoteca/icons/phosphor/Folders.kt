package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Folders: ImageVector
    get() {
        if (_Folders != null) {
            return _Folders!!
        }
        _Folders = ImageVector.Builder(
            name = "Folders",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228f, 56f)
                horizontalLineTo(160f)
                lineTo(133.33f, 36f)
                arcToRelative(20.12f, 20.12f, 0f, false, false, -12f, -4f)
                horizontalLineTo(76f)
                arcTo(20f, 20f, 0f, false, false, 56f, 52f)
                verticalLineTo(72f)
                horizontalLineTo(36f)
                arcTo(20f, 20f, 0f, false, false, 16f, 92f)
                verticalLineTo(204f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(188.89f)
                arcTo(19.13f, 19.13f, 0f, false, false, 208f, 204.89f)
                verticalLineTo(184f)
                horizontalLineToRelative(20.89f)
                arcTo(19.13f, 19.13f, 0f, false, false, 248f, 164.89f)
                verticalLineTo(76f)
                arcTo(20f, 20f, 0f, false, false, 228f, 56f)
                close()
                moveTo(184f, 200f)
                horizontalLineTo(40f)
                verticalLineTo(96f)
                horizontalLineTo(80f)
                lineToRelative(26.67f, 20f)
                arcToRelative(20.12f, 20.12f, 0f, false, false, 12f, 4f)
                horizontalLineTo(184f)
                close()
                moveToRelative(40f, -40f)
                horizontalLineTo(208f)
                verticalLineTo(116f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(120f)
                lineTo(93.33f, 76f)
                arcToRelative(20.12f, 20.12f, 0f, false, false, -12f, -4f)
                horizontalLineTo(80f)
                verticalLineTo(56f)
                horizontalLineToRelative(40f)
                lineToRelative(26.67f, 20f)
                arcToRelative(20.12f, 20.12f, 0f, false, false, 12f, 4f)
                horizontalLineTo(224f)
                close()
            }
        }.build()
        return _Folders!!
    }

@Suppress("ObjectPropertyName")
private var _Folders: ImageVector? = null
