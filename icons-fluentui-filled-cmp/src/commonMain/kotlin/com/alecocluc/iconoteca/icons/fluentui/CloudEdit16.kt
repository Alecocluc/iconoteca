package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CloudEdit16: ImageVector
    get() {
        if (_CloudEdit16 != null) {
            return _CloudEdit16!!
        }
        _CloudEdit16 = ImageVector.Builder(
            name = "CloudEdit16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 2f)
                arcToRelative(4f, 4f, 0f, false, false, -3.97f, 3.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0.22f, 6.5f)
                horizontalLineToRelative(1.22f)
                curveToRelative(0.16f, -0.5f, 0.43f, -0.96f, 0.8f, -1.33f)
                lineToRelative(4.83f, -4.83f)
                curveToRelative(0.25f, -0.25f, 0.53f, -0.44f, 0.83f, -0.58f)
                arcTo(4f, 4f, 0f, false, false, 8f, 2f)
                close()
                moveToRelative(-1.02f, 9.38f)
                lineToRelative(4.83f, -4.83f)
                arcToRelative(1.87f, 1.87f, 0f, true, true, 2.64f, 2.64f)
                lineToRelative(-4.83f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -1.02f, 0.58f)
                lineToRelative(-1.5f, 0.37f)
                arcToRelative(0.89f, 0.89f, 0f, false, true, -1.07f, -1.07f)
                lineToRelative(0.37f, -1.5f)
                curveToRelative(0.1f, -0.39f, 0.3f, -0.74f, 0.58f, -1.02f)
                close()
            }
        }.build()
        return _CloudEdit16!!
    }

@Suppress("ObjectPropertyName")
private var _CloudEdit16: ImageVector? = null
