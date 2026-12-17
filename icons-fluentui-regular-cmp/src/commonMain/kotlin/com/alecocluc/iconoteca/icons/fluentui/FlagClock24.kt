package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FlagClock24: ImageVector
    get() {
        if (_FlagClock24 != null) {
            return _FlagClock24!!
        }
        _FlagClock24 = ImageVector.Builder(
            name = "FlagClock24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.75f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(17.6f)
                curveToRelative(0.06f, 0.37f, 0.37f, 0.65f, 0.75f, 0.65f)
                horizontalLineToRelative(0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.65f, -0.75f)
                verticalLineTo(16.5f)
                horizontalLineToRelative(6.58f)
                curveToRelative(0.08f, -0.52f, 0.22f, -1.03f, 0.42f, -1.5f)
                horizontalLineToRelative(-7f)
                verticalLineTo(4.5f)
                horizontalLineToRelative(14.25f)
                lineToRelative(-3.6f, 4.8f)
                curveToRelative(-0.2f, 0.27f, -0.2f, 0.63f, 0f, 0.9f)
                lineToRelative(0.75f, 1f)
                arcToRelative(6.51f, 6.51f, 0f, false, true, 1.73f, -0.2f)
                lineToRelative(-0.94f, -1.25f)
                lineToRelative(4.16f, -5.55f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.6f, -1.2f)
                horizontalLineTo(3.75f)
                close()
                moveTo(23f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveTo(17.5f, 14f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(17f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _FlagClock24!!
    }

@Suppress("ObjectPropertyName")
private var _FlagClock24: ImageVector? = null
