package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Shapes: ImageVector
    get() {
        if (_Shapes != null) {
            return _Shapes!!
        }
        _Shapes = ImageVector.Builder(
            name = "Shapes",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(67.79f, 62.74f)
                arcToRelative(4f, 4f, 0f, false, false, -7.58f, 0f)
                lineToRelative(-40f, 120f)
                arcTo(4f, 4f, 0f, false, false, 24f, 188f)
                horizontalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, false, 3.79f, -5.26f)
                close()
                moveTo(29.55f, 180f)
                lineTo(64f, 76.65f)
                lineTo(98.45f, 180f)
                close()
                moveTo(204f, 76f)
                arcToRelative(48f, 48f, 0f, true, false, -48f, 48f)
                arcTo(48.05f, 48.05f, 0f, false, false, 204f, 76f)
                close()
                moveToRelative(-88f, 0f)
                arcToRelative(40f, 40f, 0f, true, true, 40f, 40f)
                arcTo(40f, 40f, 0f, false, true, 116f, 76f)
                close()
                moveToRelative(108f, 72f)
                horizontalLineTo(136f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(56f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(88f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(152f)
                arcTo(4f, 4f, 0f, false, false, 224f, 148f)
                close()
                moveToRelative(-4f, 56f)
                horizontalLineTo(140f)
                verticalLineTo(156f)
                horizontalLineToRelative(80f)
                close()
            }
        }.build()
        return _Shapes!!
    }

@Suppress("ObjectPropertyName")
private var _Shapes: ImageVector? = null
