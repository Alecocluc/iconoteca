package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WheelchairAccess20: ImageVector
    get() {
        if (_WheelchairAccess20 != null) {
            return _WheelchairAccess20!!
        }
        _WheelchairAccess20 = ImageVector.Builder(
            name = "WheelchairAccess20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.25f, 9.5f)
                arcToRelative(4.25f, 4.25f, 0f, true, true, 0f, 8.5f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 0f, -8.5f)
                close()
                moveToRelative(0.02f, -5.26f)
                curveToRelative(0.4f, -0.3f, 0.95f, -0.32f, 1.38f, -0.06f)
                lineToRelative(3.4f, 2.09f)
                lineToRelative(0.89f, 0.53f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0.31f, 1.87f)
                lineToRelative(-1.52f, 1.83f)
                horizontalLineToRelative(3.52f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.22f, 1.52f)
                lineToRelative(-1f, 4.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.44f, -0.54f)
                lineToRelative(0.66f, -2.98f)
                horizontalLineToRelative(-1.24f)
                arcToRelative(5.25f, 5.25f, 0f, false, false, -3.83f, -4.32f)
                lineToRelative(0.88f, -1.04f)
                lineToRelative(-1.38f, -0.85f)
                lineToRelative(-1.06f, 0.9f)
                arcTo(1.25f, 1.25f, 0f, false, true, 5.44f, 5.8f)
                lineToRelative(1.75f, -1.5f)
                lineToRelative(0.08f, -0.06f)
                close()
                moveTo(14f, 2f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -4f)
                close()
            }
        }.build()
        return _WheelchairAccess20!!
    }

@Suppress("ObjectPropertyName")
private var _WheelchairAccess20: ImageVector? = null
