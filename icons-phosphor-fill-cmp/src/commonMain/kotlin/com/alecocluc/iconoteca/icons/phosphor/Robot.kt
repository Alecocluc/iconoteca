package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Robot: ImageVector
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
                moveTo(200f, 48f)
                horizontalLineTo(136f)
                verticalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(48f)
                horizontalLineTo(56f)
                arcTo(32f, 32f, 0f, false, false, 24f, 80f)
                verticalLineTo(192f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, 32f)
                horizontalLineTo(200f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, -32f)
                verticalLineTo(80f)
                arcTo(32f, 32f, 0f, false, false, 200f, 48f)
                close()
                moveTo(172f, 96f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 172f, 96f)
                close()
                moveTo(96f, 184f)
                horizontalLineTo(80f)
                arcToRelative(16f, 16f, 0f, false, true, 0f, -32f)
                horizontalLineTo(96f)
                close()
                moveTo(84f, 120f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 84f, 120f)
                close()
                moveToRelative(60f, 64f)
                horizontalLineTo(112f)
                verticalLineTo(152f)
                horizontalLineToRelative(32f)
                close()
                moveToRelative(32f, 0f)
                horizontalLineTo(160f)
                verticalLineTo(152f)
                horizontalLineToRelative(16f)
                arcToRelative(16f, 16f, 0f, false, true, 0f, 32f)
                close()
            }
        }.build()
        return _Robot!!
    }

@Suppress("ObjectPropertyName")
private var _Robot: ImageVector? = null
