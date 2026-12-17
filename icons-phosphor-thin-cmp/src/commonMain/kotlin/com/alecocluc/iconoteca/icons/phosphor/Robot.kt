package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Robot: ImageVector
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
                moveTo(200f, 52f)
                horizontalLineTo(132f)
                verticalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(52f)
                horizontalLineTo(56f)
                arcTo(28f, 28f, 0f, false, false, 28f, 80f)
                verticalLineTo(192f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, 28f)
                horizontalLineTo(200f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, -28f)
                verticalLineTo(80f)
                arcTo(28f, 28f, 0f, false, false, 200f, 52f)
                close()
                moveToRelative(20f, 140f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(56f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(80f)
                arcTo(20f, 20f, 0f, false, true, 56f, 60f)
                horizontalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20f)
                close()
                moveToRelative(-56f, -52f)
                horizontalLineTo(92f)
                arcToRelative(24f, 24f, 0f, false, false, 0f, 48f)
                horizontalLineToRelative(72f)
                arcToRelative(24f, 24f, 0f, false, false, 0f, -48f)
                close()
                moveToRelative(-24f, 8f)
                verticalLineToRelative(32f)
                horizontalLineTo(116f)
                verticalLineTo(148f)
                close()
                moveTo(76f, 164f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, -16f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(32f)
                horizontalLineTo(92f)
                arcTo(16f, 16f, 0f, false, true, 76f, 164f)
                close()
                moveToRelative(88f, 16f)
                horizontalLineTo(148f)
                verticalLineTo(148f)
                horizontalLineToRelative(16f)
                arcToRelative(16f, 16f, 0f, false, true, 0f, 32f)
                close()
                moveTo(76f, 108f)
                arcToRelative(8f, 8f, 0f, true, true, 8f, 8f)
                arcTo(8f, 8f, 0f, false, true, 76f, 108f)
                close()
                moveToRelative(88f, 0f)
                arcToRelative(8f, 8f, 0f, true, true, 8f, 8f)
                arcTo(8f, 8f, 0f, false, true, 164f, 108f)
                close()
            }
        }.build()
        return _Robot!!
    }

@Suppress("ObjectPropertyName")
private var _Robot: ImageVector? = null
