package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LineHorizontal1DashDotDash20: ImageVector
    get() {
        if (_LineHorizontal1DashDotDash20 != null) {
            return _LineHorizontal1DashDotDash20!!
        }
        _LineHorizontal1DashDotDash20 = ImageVector.Builder(
            name = "LineHorizontal1DashDotDash20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 11.75f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0f, -3.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, 3.5f)
                close()
                moveTo(2.75f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2.5f)
                close()
                moveToRelative(12f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2.5f)
                close()
            }
        }.build()
        return _LineHorizontal1DashDotDash20!!
    }

@Suppress("ObjectPropertyName")
private var _LineHorizontal1DashDotDash20: ImageVector? = null
