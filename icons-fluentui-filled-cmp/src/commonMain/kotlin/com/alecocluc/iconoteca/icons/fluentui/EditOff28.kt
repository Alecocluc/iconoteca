package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EditOff28: ImageVector
    get() {
        if (_EditOff28 != null) {
            return _EditOff28!!
        }
        _EditOff28 = ImageVector.Builder(
            name = "EditOff28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(16.25f, 17.31f)
                lineToRelative(8.47f, 8.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(8.47f, 8.47f)
                lineToRelative(-6.19f, 6.19f)
                curveToRelative(-0.44f, 0.44f, -0.76f, 0.98f, -0.93f, 1.58f)
                lineToRelative(-1.54f, 5.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.92f, 0.92f)
                lineToRelative(5.53f, -1.54f)
                curveToRelative(0.6f, -0.17f, 1.14f, -0.5f, 1.58f, -0.93f)
                lineToRelative(6.19f, -6.19f)
                close()
                moveToRelative(-3.44f, -7.68f)
                lineToRelative(5.56f, 5.56f)
                lineToRelative(3.88f, -3.88f)
                lineToRelative(-5.56f, -5.56f)
                lineToRelative(-3.88f, 3.88f)
                close()
                moveToRelative(6.48f, -6.48f)
                arcToRelative(3.93f, 3.93f, 0f, true, true, 5.56f, 5.56f)
                lineToRelative(-1.54f, 1.54f)
                lineToRelative(-5.56f, -5.56f)
                lineToRelative(1.54f, -1.54f)
                close()
            }
        }.build()
        return _EditOff28!!
    }

@Suppress("ObjectPropertyName")
private var _EditOff28: ImageVector? = null
