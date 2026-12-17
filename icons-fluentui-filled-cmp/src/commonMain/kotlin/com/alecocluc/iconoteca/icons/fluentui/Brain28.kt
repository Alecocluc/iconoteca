package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Brain28: ImageVector
    get() {
        if (_Brain28 != null) {
            return _Brain28!!
        }
        _Brain28 = ImageVector.Builder(
            name = "Brain28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.88f, 2f)
                curveToRelative(0.89f, 0f, 1.71f, 0.3f, 2.37f, 0.81f)
                verticalLineToRelative(22.2f)
                arcToRelative(4.2f, 4.2f, 0f, false, true, -6.82f, -2.33f)
                lineToRelative(-0.04f, -0.2f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, -1.73f, -9f)
                arcToRelative(4.49f, 4.49f, 0f, false, true, 2.36f, -7.95f)
                arcTo(3.87f, 3.87f, 0f, false, true, 10.88f, 2f)
                close()
                moveToRelative(6.24f, 0f)
                arcToRelative(3.87f, 3.87f, 0f, false, true, 3.86f, 3.53f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 2.36f, 7.96f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, -1.73f, 9f)
                lineToRelative(-0.04f, 0.18f)
                arcToRelative(4.2f, 4.2f, 0f, false, true, -6.82f, 2.34f)
                verticalLineTo(2.81f)
                arcTo(3.86f, 3.86f, 0f, false, true, 17.13f, 2f)
                close()
            }
        }.build()
        return _Brain28!!
    }

@Suppress("ObjectPropertyName")
private var _Brain28: ImageVector? = null
