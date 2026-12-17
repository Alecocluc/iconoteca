package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FileLock: ImageVector
    get() {
        if (_FileLock != null) {
            return _FileLock!!
        }
        _FileLock = ImageVector.Builder(
            name = "FileLock",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 178f)
                horizontalLineTo(110f)
                verticalLineToRelative(-6f)
                arcToRelative(26f, 26f, 0f, false, false, -52f, 0f)
                verticalLineToRelative(6f)
                horizontalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(72f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(184f)
                arcTo(6f, 6f, 0f, false, false, 120f, 178f)
                close()
                moveToRelative(-50f, -6f)
                arcToRelative(14f, 14f, 0f, false, true, 28f, 0f)
                verticalLineToRelative(6f)
                horizontalLineTo(70f)
                close()
                moveToRelative(44f, 46f)
                horizontalLineTo(54f)
                verticalLineTo(190f)
                horizontalLineToRelative(60f)
                close()
                moveTo(212.24f, 83.76f)
                lineToRelative(-56f, -56f)
                arcTo(6f, 6f, 0f, false, false, 152f, 26f)
                horizontalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 42f, 40f)
                verticalLineToRelative(88f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(90f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(50f)
                verticalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(40f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(88f)
                arcTo(6f, 6f, 0f, false, false, 212.24f, 83.76f)
                close()
                moveTo(158f, 46.48f)
                lineTo(193.52f, 82f)
                horizontalLineTo(158f)
                close()
            }
        }.build()
        return _FileLock!!
    }

@Suppress("ObjectPropertyName")
private var _FileLock: ImageVector? = null
