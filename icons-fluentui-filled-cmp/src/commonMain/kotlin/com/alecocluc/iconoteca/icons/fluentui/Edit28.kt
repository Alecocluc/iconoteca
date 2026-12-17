package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Edit28: ImageVector
    get() {
        if (_Edit28 != null) {
            return _Edit28!!
        }
        _Edit28 = ImageVector.Builder(
            name = "Edit28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.29f, 3.15f)
                arcToRelative(3.93f, 3.93f, 0f, true, true, 5.56f, 5.56f)
                lineToRelative(-1.54f, 1.54f)
                lineToRelative(-5.56f, -5.56f)
                lineToRelative(1.54f, -1.54f)
                close()
                moveToRelative(-2.6f, 2.6f)
                lineTo(4.5f, 17.94f)
                curveToRelative(-0.44f, 0.44f, -0.76f, 0.98f, -0.93f, 1.58f)
                lineToRelative(-1.54f, 5.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.92f, 0.92f)
                lineToRelative(5.53f, -1.54f)
                curveToRelative(0.6f, -0.17f, 1.14f, -0.5f, 1.58f, -0.93f)
                lineTo(22.25f, 11.3f)
                lineToRelative(-5.56f, -5.56f)
                close()
            }
        }.build()
        return _Edit28!!
    }

@Suppress("ObjectPropertyName")
private var _Edit28: ImageVector? = null
