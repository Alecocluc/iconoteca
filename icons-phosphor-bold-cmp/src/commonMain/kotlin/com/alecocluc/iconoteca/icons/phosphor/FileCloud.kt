package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FileCloud: ImageVector
    get() {
        if (_FileCloud != null) {
            return _FileCloud!!
        }
        _FileCloud = ImageVector.Builder(
            name = "FileCloud",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216.49f, 79.52f)
                lineToRelative(-56f, -56f)
                arcTo(12f, 12f, 0f, false, false, 152f, 20f)
                horizontalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 36f, 40f)
                verticalLineToRelative(84f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(44f)
                horizontalLineToRelative(76f)
                verticalLineTo(92f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(48f)
                verticalLineTo(212f)
                horizontalLineTo(180f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(20f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(88f)
                arcTo(12f, 12f, 0f, false, false, 216.49f, 79.52f)
                close()
                moveTo(160f, 57f)
                lineToRelative(23f, 23f)
                horizontalLineTo(160f)
                close()
                moveToRelative(-52f, 67f)
                arcToRelative(56f, 56f, 0f, false, false, -50.65f, 32.09f)
                arcTo(40f, 40f, 0f, false, false, 60f, 236f)
                horizontalLineToRelative(48f)
                arcToRelative(56f, 56f, 0f, false, false, 0f, -112f)
                close()
                moveToRelative(0f, 88f)
                horizontalLineTo(60f)
                arcToRelative(16f, 16f, 0f, false, true, -6.54f, -30.6f)
                arcToRelative(12f, 12f, 0f, false, false, 22.67f, -4.32f)
                arcToRelative(32.78f, 32.78f, 0f, false, true, 0.92f, -5.3f)
                curveToRelative(0.12f, -0.36f, 0.22f, -0.72f, 0.31f, -1.09f)
                arcTo(32f, 32f, 0f, true, true, 108f, 212f)
                close()
            }
        }.build()
        return _FileCloud!!
    }

@Suppress("ObjectPropertyName")
private var _FileCloud: ImageVector? = null
