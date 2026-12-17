package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PlugConnectedAdd20: ImageVector
    get() {
        if (_PlugConnectedAdd20 != null) {
            return _PlugConnectedAdd20!!
        }
        _PlugConnectedAdd20 = ImageVector.Builder(
            name = "PlugConnectedAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.78f, 3.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineToRelative(-2.45f, 2.45f)
                arcToRelative(4.04f, 4.04f, 0f, false, false, -5.12f, 0.48f)
                lineToRelative(-0.3f, 0.3f)
                arcToRelative(1.49f, 1.49f, 0f, false, false, 0f, 2.1f)
                lineToRelative(2.46f, 2.47f)
                arcToRelative(5.48f, 5.48f, 0f, false, true, 4.55f, -0.85f)
                arcToRelative(4.04f, 4.04f, 0f, false, false, -0.53f, -3.44f)
                lineToRelative(2.45f, -2.45f)
                close()
                moveTo(7.55f, 8.85f)
                lineToRelative(2.47f, 2.46f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, -0.85f, 4.55f)
                arcToRelative(4.04f, 4.04f, 0f, false, true, -3.44f, -0.53f)
                lineToRelative(-2.45f, 2.45f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineToRelative(2.45f, -2.45f)
                arcToRelative(4.04f, 4.04f, 0f, false, true, 0.48f, -5.12f)
                lineToRelative(0.3f, -0.3f)
                arcToRelative(1.49f, 1.49f, 0f, false, true, 2.1f, 0f)
                close()
                moveToRelative(9.45f, 9.4f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -5f, -7.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 5f, 7.5f)
                close()
                moveToRelative(-2.15f, -6.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.85f, 0.35f)
                verticalLineTo(14f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(14f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(15f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(15f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, -0.35f)
                close()
            }
        }.build()
        return _PlugConnectedAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _PlugConnectedAdd20: ImageVector? = null
