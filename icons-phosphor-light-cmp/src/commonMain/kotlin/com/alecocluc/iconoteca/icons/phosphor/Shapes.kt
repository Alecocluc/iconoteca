package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Shapes: ImageVector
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
                moveTo(69.69f, 62.1f)
                arcToRelative(6f, 6f, 0f, false, false, -11.38f, 0f)
                lineToRelative(-40f, 120f)
                arcTo(6f, 6f, 0f, false, false, 24f, 190f)
                horizontalLineToRelative(80f)
                arcToRelative(6f, 6f, 0f, false, false, 5.69f, -7.9f)
                close()
                moveTo(32.32f, 178f)
                lineTo(64f, 83f)
                lineToRelative(31.68f, 95f)
                close()
                moveTo(206f, 76f)
                arcToRelative(50f, 50f, 0f, true, false, -50f, 50f)
                arcTo(50.06f, 50.06f, 0f, false, false, 206f, 76f)
                close()
                moveToRelative(-88f, 0f)
                arcToRelative(38f, 38f, 0f, true, true, 38f, 38f)
                arcTo(38f, 38f, 0f, false, true, 118f, 76f)
                close()
                moveToRelative(106f, 70f)
                horizontalLineTo(136f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(56f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(88f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(152f)
                arcTo(6f, 6f, 0f, false, false, 224f, 146f)
                close()
                moveToRelative(-6f, 56f)
                horizontalLineTo(142f)
                verticalLineTo(158f)
                horizontalLineToRelative(76f)
                close()
            }
        }.build()
        return _Shapes!!
    }

@Suppress("ObjectPropertyName")
private var _Shapes: ImageVector? = null
