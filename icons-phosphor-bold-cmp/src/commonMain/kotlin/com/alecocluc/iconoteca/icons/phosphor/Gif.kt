package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Gif: ImageVector
    get() {
        if (_Gif != null) {
            return _Gif!!
        }
        _Gif = ImageVector.Builder(
            name = "Gif",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(148f, 72f)
                verticalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveToRelative(76f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(140f)
                horizontalLineToRelative(28f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(188f)
                verticalLineTo(84f)
                close()
                moveTo(96f, 116f)
                horizontalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(84f)
                verticalLineToRelative(12f)
                arcToRelative(20f, 20f, 0f, false, true, -40f, 0f)
                verticalLineTo(104f)
                arcTo(20f, 20f, 0f, false, true, 64f, 84f)
                arcTo(21.8f, 21.8f, 0f, false, true, 82.35f, 94.22f)
                arcToRelative(12f, 12f, 0f, false, false, 20.53f, -12.44f)
                arcTo(45.67f, 45.67f, 0f, false, false, 64f, 60f)
                arcToRelative(44.05f, 44.05f, 0f, false, false, -44f, 44f)
                verticalLineToRelative(48f)
                arcToRelative(44f, 44f, 0f, false, false, 88f, 0f)
                verticalLineTo(128f)
                arcTo(12f, 12f, 0f, false, false, 96f, 116f)
                close()
            }
        }.build()
        return _Gif!!
    }

@Suppress("ObjectPropertyName")
private var _Gif: ImageVector? = null
