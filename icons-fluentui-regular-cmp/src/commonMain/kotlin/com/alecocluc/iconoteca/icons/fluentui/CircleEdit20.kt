package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CircleEdit20: ImageVector
    get() {
        if (_CircleEdit20 != null) {
            return _CircleEdit20!!
        }
        _CircleEdit20 = ImageVector.Builder(
            name = "CircleEdit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 3f)
                arcToRelative(7f, 7f, 0f, false, false, -0.77f, 13.96f)
                lineToRelative(-0.17f, 0.7f)
                curveToRelative(-0.03f, 0.09f, -0.04f, 0.18f, -0.05f, 0.28f)
                arcToRelative(8f, 8f, 0f, true, true, 8.94f, -8.82f)
                curveToRelative(-0.33f, -0.1f, -0.68f, -0.14f, -1.02f, -0.11f)
                arcTo(7f, 7f, 0f, false, false, 10f, 3f)
                close()
                moveToRelative(0.98f, 12.38f)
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
        return _CircleEdit20!!
    }

@Suppress("ObjectPropertyName")
private var _CircleEdit20: ImageVector? = null
