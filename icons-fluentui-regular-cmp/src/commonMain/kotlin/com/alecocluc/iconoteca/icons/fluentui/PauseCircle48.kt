package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PauseCircle48: ImageVector
    get() {
        if (_PauseCircle48 != null) {
            return _PauseCircle48!!
        }
        _PauseCircle48 = ImageVector.Builder(
            name = "PauseCircle48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 16.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                verticalLineToRelative(14.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineToRelative(-14.5f)
                close()
                moveToRelative(10.75f, -1.25f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(14.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineToRelative(-14.5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                close()
                moveTo(24f, 4f)
                arcToRelative(20f, 20f, 0f, true, true, 0f, 40f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, -40f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(17.5f, 17.5f, 0f, true, false, 0f, 35f)
                arcToRelative(17.5f, 17.5f, 0f, false, false, 0f, -35f)
                close()
            }
        }.build()
        return _PauseCircle48!!
    }

@Suppress("ObjectPropertyName")
private var _PauseCircle48: ImageVector? = null
