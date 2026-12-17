package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StarHalf28: ImageVector
    get() {
        if (_StarHalf28 != null) {
            return _StarHalf28!!
        }
        _StarHalf28 = ImageVector.Builder(
            name = "StarHalf28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 3.1f)
                curveToRelative(-0.52f, 0f, -1.03f, 0.27f, -1.3f, 0.8f)
                lineToRelative(-2.69f, 5.46f)
                lineToRelative(-6.02f, 0.87f)
                arcToRelative(1.45f, 1.45f, 0f, false, false, -0.8f, 2.48f)
                lineToRelative(4.35f, 4.24f)
                lineToRelative(-1.02f, 6f)
                arcToRelative(1.45f, 1.45f, 0f, false, false, 2.1f, 1.52f)
                lineTo(14f, 21.65f)
                verticalLineTo(3.1f)
                close()
            }
        }.build()
        return _StarHalf28!!
    }

@Suppress("ObjectPropertyName")
private var _StarHalf28: ImageVector? = null
