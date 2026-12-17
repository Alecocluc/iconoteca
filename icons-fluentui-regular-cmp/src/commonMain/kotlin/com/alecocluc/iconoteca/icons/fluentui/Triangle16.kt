package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Triangle16: ImageVector
    get() {
        if (_Triangle16 != null) {
            return _Triangle16!!
        }
        _Triangle16 = ImageVector.Builder(
            name = "Triangle16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.69f, 1.78f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.63f, 0f)
                lineToRelative(5.5f, 10f)
                arcTo(1.5f, 1.5f, 0f, false, true, 13.5f, 14f)
                horizontalLineToRelative(-11f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.31f, -2.22f)
                lineToRelative(5.5f, -10f)
                close()
                moveToRelative(1.75f, 0.48f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.88f, 0f)
                lineToRelative(-5.5f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.44f, 0.74f)
                horizontalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.44f, -0.74f)
                lineToRelative(-5.5f, -10f)
                close()
            }
        }.build()
        return _Triangle16!!
    }

@Suppress("ObjectPropertyName")
private var _Triangle16: ImageVector? = null
