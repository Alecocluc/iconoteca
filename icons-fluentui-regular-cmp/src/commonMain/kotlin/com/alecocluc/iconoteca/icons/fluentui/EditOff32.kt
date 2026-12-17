package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EditOff32: ImageVector
    get() {
        if (_EditOff32 != null) {
            return _EditOff32!!
        }
        _EditOff32 = ImageVector.Builder(
            name = "EditOff32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(18.75f, 20.16f)
                lineToRelative(9.54f, 9.55f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.42f)
                lineToRelative(-26f, -26f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 1.42f)
                lineToRelative(9.55f, 9.54f)
                lineToRelative(-7.48f, 7.48f)
                arcToRelative(3.7f, 3.7f, 0f, false, false, -1f, 1.84f)
                lineToRelative(-1.34f, 6.22f)
                arcToRelative(1f, 1f, 0f, false, false, 1.19f, 1.19f)
                lineToRelative(6.22f, -1.34f)
                arcToRelative(3.7f, 3.7f, 0f, false, false, 1.84f, -1f)
                lineToRelative(7.48f, -7.48f)
                close()
                moveToRelative(-1.41f, -1.41f)
                lineToRelative(-7.48f, 7.48f)
                curveToRelative(-0.24f, 0.23f, -0.53f, 0.39f, -0.85f, 0.46f)
                lineToRelative(-4.7f, 1f)
                lineToRelative(1f, -4.7f)
                curveToRelative(0.07f, -0.32f, 0.23f, -0.62f, 0.46f, -0.85f)
                lineToRelative(7.48f, -7.48f)
                lineToRelative(4.09f, 4.09f)
                close()
                moveToRelative(7.5f, -7.5f)
                lineToRelative(-5.03f, 5.02f)
                lineToRelative(1.42f, 1.42f)
                lineToRelative(7.33f, -7.34f)
                arcToRelative(4.89f, 4.89f, 0f, false, false, -6.91f, -6.92f)
                lineToRelative(-7.34f, 7.34f)
                lineToRelative(1.42f, 1.42f)
                lineToRelative(5.02f, -5.03f)
                lineToRelative(4.09f, 4.09f)
                close()
                moveToRelative(-1.78f, -6.4f)
                arcToRelative(2.89f, 2.89f, 0f, false, true, 4.09f, 4.08f)
                lineToRelative(-0.9f, 0.9f)
                lineToRelative(-4.09f, -4.08f)
                lineToRelative(0.9f, -0.9f)
                close()
            }
        }.build()
        return _EditOff32!!
    }

@Suppress("ObjectPropertyName")
private var _EditOff32: ImageVector? = null
