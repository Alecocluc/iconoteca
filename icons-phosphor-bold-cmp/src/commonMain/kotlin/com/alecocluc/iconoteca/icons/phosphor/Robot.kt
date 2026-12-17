package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Robot: ImageVector
    get() {
        if (_Robot != null) {
            return _Robot!!
        }
        _Robot = ImageVector.Builder(
            name = "Robot",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 44f)
                horizontalLineTo(140f)
                verticalLineTo(16f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(44f)
                horizontalLineTo(56f)
                arcTo(36f, 36f, 0f, false, false, 20f, 80f)
                verticalLineTo(192f)
                arcToRelative(36f, 36f, 0f, false, false, 36f, 36f)
                horizontalLineTo(200f)
                arcToRelative(36f, 36f, 0f, false, false, 36f, -36f)
                verticalLineTo(80f)
                arcTo(36f, 36f, 0f, false, false, 200f, 44f)
                close()
                moveToRelative(12f, 148f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(80f)
                arcTo(12f, 12f, 0f, false, true, 56f, 68f)
                horizontalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                close()
                moveToRelative(-48f, -64f)
                horizontalLineTo(92f)
                arcToRelative(32f, 32f, 0f, false, false, 0f, 64f)
                horizontalLineToRelative(72f)
                arcToRelative(32f, 32f, 0f, false, false, 0f, -64f)
                close()
                moveToRelative(-28f, 24f)
                verticalLineToRelative(16f)
                horizontalLineTo(120f)
                verticalLineTo(152f)
                close()
                moveToRelative(-52f, 8f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(16f)
                horizontalLineTo(92f)
                arcTo(8f, 8f, 0f, false, true, 84f, 160f)
                close()
                moveToRelative(80f, 8f)
                horizontalLineToRelative(-4f)
                verticalLineTo(152f)
                horizontalLineToRelative(4f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
                moveTo(68f, 100f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 68f, 100f)
                close()
                moveToRelative(88f, 0f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 156f, 100f)
                close()
            }
        }.build()
        return _Robot!!
    }

@Suppress("ObjectPropertyName")
private var _Robot: ImageVector? = null
