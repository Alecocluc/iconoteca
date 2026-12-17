package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Triangle32: ImageVector
    get() {
        if (_Triangle32 != null) {
            return _Triangle32!!
        }
        _Triangle32 = ImageVector.Builder(
            name = "Triangle32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.15f, 4.68f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 5.7f, 0f)
                lineToRelative(10.74f, 19.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 26.74f, 29f)
                horizontalLineTo(5.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -2.85f, -4.82f)
                lineToRelative(10.75f, -19.5f)
                close()
                moveToRelative(3.95f, 0.97f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.2f, 0f)
                lineTo(4.17f, 25.15f)
                curveToRelative(-0.46f, 0.83f, 0.14f, 1.85f, 1.1f, 1.85f)
                horizontalLineToRelative(21.48f)
                curveToRelative(0.95f, 0f, 1.56f, -1.02f, 1.1f, -1.85f)
                lineTo(17.1f, 5.65f)
                close()
            }
        }.build()
        return _Triangle32!!
    }

@Suppress("ObjectPropertyName")
private var _Triangle32: ImageVector? = null
