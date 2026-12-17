package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SportAmericanFootball24: ImageVector
    get() {
        if (_SportAmericanFootball24 != null) {
            return _SportAmericanFootball24!!
        }
        _SportAmericanFootball24 = ImageVector.Builder(
            name = "SportAmericanFootball24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.38f, 11.5f)
                arcToRelative(14.78f, 14.78f, 0f, false, true, -9.97f, 9.9f)
                lineToRelative(-8.82f, -8.8f)
                arcToRelative(14.78f, 14.78f, 0f, false, true, 9.91f, -9.98f)
                lineToRelative(8.88f, 8.88f)
                close()
                moveToRelative(-7.66f, -2.28f)
                lineToRelative(-4.5f, 4.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(4.5f, -4.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                close()
                moveTo(2.2f, 14.32f)
                lineToRelative(7.48f, 7.48f)
                curveToRelative(-0.8f, 0.13f, -1.6f, 0.2f, -2.43f, 0.2f)
                horizontalLineToRelative(-1f)
                arcTo(4.25f, 4.25f, 0f, false, true, 2f, 17.75f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.83f, 0.07f, -1.64f, 0.2f, -2.43f)
                close()
                moveToRelative(12.02f, -12.1f)
                lineToRelative(7.56f, 7.56f)
                curveToRelative(0.15f, -0.82f, 0.22f, -1.67f, 0.22f, -2.53f)
                verticalLineToRelative(-1f)
                curveTo(22f, 3.9f, 20.1f, 2f, 17.75f, 2f)
                horizontalLineToRelative(-1f)
                curveToRelative(-0.86f, 0f, -1.71f, 0.07f, -2.53f, 0.22f)
                close()
            }
        }.build()
        return _SportAmericanFootball24!!
    }

@Suppress("ObjectPropertyName")
private var _SportAmericanFootball24: ImageVector? = null
