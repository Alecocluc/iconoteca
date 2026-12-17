package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Robot: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(200f, 56f)
                horizontalLineTo(56f)
                arcTo(24f, 24f, 0f, false, false, 32f, 80f)
                verticalLineTo(192f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, 24f)
                horizontalLineTo(200f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, -24f)
                verticalLineTo(80f)
                arcTo(24f, 24f, 0f, false, false, 200f, 56f)
                close()
                moveTo(164f, 184f)
                horizontalLineTo(92f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, -40f)
                horizontalLineToRelative(72f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, 40f)
                close()
            }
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
                moveToRelative(16f, 144f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(56f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(80f)
                arcTo(16f, 16f, 0f, false, true, 56f, 64f)
                horizontalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                close()
                moveToRelative(-52f, -56f)
                horizontalLineTo(92f)
                arcToRelative(28f, 28f, 0f, false, false, 0f, 56f)
                horizontalLineToRelative(72f)
                arcToRelative(28f, 28f, 0f, false, false, 0f, -56f)
                close()
                moveToRelative(-28f, 16f)
                verticalLineToRelative(24f)
                horizontalLineTo(120f)
                verticalLineTo(152f)
                close()
                moveTo(80f, 164f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(24f)
                horizontalLineTo(92f)
                arcTo(12f, 12f, 0f, false, true, 80f, 164f)
                close()
                moveToRelative(84f, 12f)
                horizontalLineTo(152f)
                verticalLineTo(152f)
                horizontalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                close()
                moveTo(72f, 108f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 72f, 108f)
                close()
                moveToRelative(88f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 160f, 108f)
                close()
            }
        }.build()
        return _Robot!!
    }

@Suppress("ObjectPropertyName")
private var _Robot: ImageVector? = null
