package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Tag: ImageVector
    get() {
        if (_Tag != null) {
            return _Tag!!
        }
        _Tag = ImageVector.Builder(
            name = "Tag",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240.49f, 138.83f)
                lineTo(141.17f, 39.51f)
                arcTo(11.93f, 11.93f, 0f, false, false, 132.69f, 36f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(92.69f)
                arcToRelative(11.93f, 11.93f, 0f, false, false, 3.51f, 8.48f)
                lineToRelative(99.32f, 99.32f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 0f)
                lineToRelative(84.69f, -84.69f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -17f)
                close()
                moveToRelative(-5.66f, 11.31f)
                lineToRelative(-84.69f, 84.69f)
                arcToRelative(4f, 4f, 0f, false, true, -5.65f, 0f)
                lineTo(45.17f, 135.51f)
                arcTo(4f, 4f, 0f, false, true, 44f, 132.69f)
                verticalLineTo(44f)
                horizontalLineToRelative(88.69f)
                arcToRelative(4f, 4f, 0f, false, true, 2.82f, 1.17f)
                lineToRelative(99.32f, 99.32f)
                arcTo(4f, 4f, 0f, false, true, 234.83f, 150.14f)
                close()
                moveTo(92f, 84f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 92f, 84f)
                close()
            }
        }.build()
        return _Tag!!
    }

@Suppress("ObjectPropertyName")
private var _Tag: ImageVector? = null
