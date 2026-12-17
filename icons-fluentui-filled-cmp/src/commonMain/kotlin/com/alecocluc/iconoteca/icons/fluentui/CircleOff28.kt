package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CircleOff28: ImageVector
    get() {
        if (_CircleOff28 != null) {
            return _CircleOff28!!
        }
        _CircleOff28 = ImageVector.Builder(
            name = "CircleOff28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.22f, 2.22f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(22.5f, 22.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineTo(21.94f, 23f)
                arcTo(12f, 12f, 0f, false, true, 5f, 6.07f)
                lineTo(2.21f, 3.27f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveTo(14f, 2f)
                arcToRelative(12f, 12f, 0f, false, true, 9.93f, 18.74f)
                lineTo(7.26f, 4.07f)
                arcTo(11.94f, 11.94f, 0f, false, true, 14f, 2f)
                close()
            }
        }.build()
        return _CircleOff28!!
    }

@Suppress("ObjectPropertyName")
private var _CircleOff28: ImageVector? = null
