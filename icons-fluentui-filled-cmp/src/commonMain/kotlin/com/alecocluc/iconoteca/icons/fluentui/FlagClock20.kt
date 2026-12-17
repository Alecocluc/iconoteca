package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FlagClock20: ImageVector
    get() {
        if (_FlagClock20 != null) {
            return _FlagClock20!!
        }
        _FlagClock20 = ImageVector.Builder(
            name = "FlagClock20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 13f)
                horizontalLineToRelative(4.2f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 5.57f, -4f)
                lineToRelative(-0.67f, -1f)
                lineToRelative(2.82f, -4.22f)
                arcTo(0.5f, 0.5f, 0f, false, false, 16.5f, 3f)
                horizontalLineToRelative(-12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(13f)
                close()
                moveToRelative(14f, 1.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveTo(14.5f, 12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(16f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _FlagClock20!!
    }

@Suppress("ObjectPropertyName")
private var _FlagClock20: ImageVector? = null
