package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Video: ImageVector
    get() {
        if (_Video != null) {
            return _Video!!
        }
        _Video = ImageVector.Builder(
            name = "Video",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 36f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 56f)
                verticalLineTo(160f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 216f, 36f)
                close()
                moveToRelative(-4f, 120f)
                horizontalLineTo(44f)
                verticalLineTo(60f)
                horizontalLineTo(212f)
                close()
                moveToRelative(24f, 52f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(224f)
                arcTo(12f, 12f, 0f, false, true, 236f, 208f)
                close()
                moveTo(104f, 128f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, true, 18.36f, -10.18f)
                lineToRelative(32f, 20f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 20.36f)
                lineToRelative(-32f, 20f)
                arcTo(12f, 12f, 0f, false, true, 104f, 128f)
                close()
            }
        }.build()
        return _Video!!
    }

@Suppress("ObjectPropertyName")
private var _Video: ImageVector? = null
