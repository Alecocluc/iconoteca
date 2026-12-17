package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Agents48: ImageVector
    get() {
        if (_Agents48 != null) {
            return _Agents48!!
        }
        _Agents48 = ImageVector.Builder(
            name = "Agents48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25.46f, 6f)
                arcToRelative(7.49f, 7.49f, 0f, false, false, -1.63f, 2.96f)
                lineTo(15.8f, 37.41f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.4f, 0.68f)
                lineToRelative(8.04f, -28.45f)
                arcTo(5f, 5f, 0f, false, true, 30.96f, 6f)
                arcToRelative(5.75f, 5.75f, 0f, false, true, 4.89f, 2.88f)
                lineToRelative(7.65f, 13.24f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 0f, 3.75f)
                lineToRelative(-8.23f, 14.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 32.02f, 42f)
                horizontalLineToRelative(-9.49f)
                arcToRelative(7.49f, 7.49f, 0f, false, false, 1.63f, -2.96f)
                lineToRelative(8.04f, -28.45f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.4f, -0.68f)
                lineToRelative(-8.04f, 28.45f)
                arcTo(5f, 5f, 0f, false, true, 17.03f, 42f)
                arcToRelative(5.75f, 5.75f, 0f, false, true, -4.88f, -2.88f)
                lineTo(4.5f, 25.88f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 0f, -3.75f)
                lineToRelative(8.23f, -14.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 15.98f, 6f)
                horizontalLineToRelative(9.48f)
                close()
            }
        }.build()
        return _Agents48!!
    }

@Suppress("ObjectPropertyName")
private var _Agents48: ImageVector? = null
