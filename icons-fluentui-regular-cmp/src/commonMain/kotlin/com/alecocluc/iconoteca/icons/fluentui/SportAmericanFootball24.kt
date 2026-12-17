package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SportAmericanFootball24: ImageVector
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
                moveTo(13.72f, 9.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-4.5f, 4.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(4.5f, -4.5f)
                close()
                moveTo(17.75f, 2f)
                curveTo(20.1f, 2f, 22f, 3.9f, 22f, 6.25f)
                verticalLineToRelative(1f)
                curveTo(22f, 15.4f, 15.4f, 22f, 7.25f, 22f)
                horizontalLineToRelative(-1f)
                arcTo(4.25f, 4.25f, 0f, false, true, 2f, 17.75f)
                verticalLineToRelative(-1f)
                curveTo(2f, 8.6f, 8.6f, 2f, 16.75f, 2f)
                horizontalLineToRelative(1f)
                close()
                moveToRelative(2.75f, 4.25f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -2.75f, -2.75f)
                horizontalLineToRelative(-1f)
                curveToRelative(-0.4f, 0f, -0.8f, 0.02f, -1.2f, 0.05f)
                lineToRelative(4.9f, 4.9f)
                curveToRelative(0.03f, -0.4f, 0.05f, -0.8f, 0.05f, -1.2f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(-0.35f, 4.02f)
                lineToRelative(-6.42f, -6.42f)
                arcToRelative(13.27f, 13.27f, 0f, false, false, -9.9f, 9.97f)
                lineToRelative(6.35f, 6.36f)
                arcToRelative(13.27f, 13.27f, 0f, false, false, 9.97f, -9.9f)
                close()
                moveToRelative(-16.6f, 5.4f)
                curveToRelative(-0.04f, 0.35f, -0.05f, 0.71f, -0.05f, 1.08f)
                verticalLineToRelative(1f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 2.75f, 2.75f)
                horizontalLineToRelative(1f)
                curveToRelative(0.37f, 0f, 0.73f, -0.01f, 1.09f, -0.04f)
                lineToRelative(-4.8f, -4.8f)
                close()
            }
        }.build()
        return _SportAmericanFootball24!!
    }

@Suppress("ObjectPropertyName")
private var _SportAmericanFootball24: ImageVector? = null
