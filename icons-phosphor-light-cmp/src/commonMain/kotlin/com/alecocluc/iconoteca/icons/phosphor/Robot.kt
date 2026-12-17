package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Robot: ImageVector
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
                moveTo(200f, 50f)
                horizontalLineTo(134f)
                verticalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(50f)
                horizontalLineTo(56f)
                arcTo(30f, 30f, 0f, false, false, 26f, 80f)
                verticalLineTo(192f)
                arcToRelative(30f, 30f, 0f, false, false, 30f, 30f)
                horizontalLineTo(200f)
                arcToRelative(30f, 30f, 0f, false, false, 30f, -30f)
                verticalLineTo(80f)
                arcTo(30f, 30f, 0f, false, false, 200f, 50f)
                close()
                moveToRelative(18f, 142f)
                arcToRelative(18f, 18f, 0f, false, true, -18f, 18f)
                horizontalLineTo(56f)
                arcToRelative(18f, 18f, 0f, false, true, -18f, -18f)
                verticalLineTo(80f)
                arcTo(18f, 18f, 0f, false, true, 56f, 62f)
                horizontalLineTo(200f)
                arcToRelative(18f, 18f, 0f, false, true, 18f, 18f)
                close()
                moveToRelative(-54f, -54f)
                horizontalLineTo(92f)
                arcToRelative(26f, 26f, 0f, false, false, 0f, 52f)
                horizontalLineToRelative(72f)
                arcToRelative(26f, 26f, 0f, false, false, 0f, -52f)
                close()
                moveToRelative(-26f, 12f)
                verticalLineToRelative(28f)
                horizontalLineTo(118f)
                verticalLineTo(150f)
                close()
                moveTo(78f, 164f)
                arcToRelative(14f, 14f, 0f, false, true, 14f, -14f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(28f)
                horizontalLineTo(92f)
                arcTo(14f, 14f, 0f, false, true, 78f, 164f)
                close()
                moveToRelative(86f, 14f)
                horizontalLineTo(150f)
                verticalLineTo(150f)
                horizontalLineToRelative(14f)
                arcToRelative(14f, 14f, 0f, false, true, 0f, 28f)
                close()
                moveTo(74f, 108f)
                arcToRelative(10f, 10f, 0f, true, true, 10f, 10f)
                arcTo(10f, 10f, 0f, false, true, 74f, 108f)
                close()
                moveToRelative(88f, 0f)
                arcToRelative(10f, 10f, 0f, true, true, 10f, 10f)
                arcTo(10f, 10f, 0f, false, true, 162f, 108f)
                close()
            }
        }.build()
        return _Robot!!
    }

@Suppress("ObjectPropertyName")
private var _Robot: ImageVector? = null
