package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudEdit16: ImageVector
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
                moveTo(5f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, -0.06f)
                lineToRelative(0.1f, -0.1f)
                curveToRelative(0.25f, -0.25f, 0.53f, -0.44f, 0.83f, -0.58f)
                arcToRelative(4f, 4f, 0f, false, false, -7.9f, 0.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 4.25f, 12f)
                horizontalLineToRelative(1.22f)
                curveToRelative(0.11f, -0.36f, 0.29f, -0.7f, 0.52f, -1f)
                horizontalLineTo(4.25f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, -4.5f)
                horizontalLineToRelative(0.25f)
                arcTo(0.5f, 0.5f, 0f, false, false, 5f, 6f)
                close()
                moveToRelative(1.98f, 5.38f)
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
