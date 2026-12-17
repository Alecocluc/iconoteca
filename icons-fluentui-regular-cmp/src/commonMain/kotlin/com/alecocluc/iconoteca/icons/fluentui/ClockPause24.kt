package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClockPause24: ImageVector
    get() {
        if (_ClockPause24 != null) {
            return _ClockPause24!!
        }
        _ClockPause24 = ImageVector.Builder(
            name = "ClockPause24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 11f)
                arcToRelative(8.5f, 8.5f, 0f, true, true, 8.19f, 8.5f)
                curveToRelative(-0.17f, 0.51f, -0.4f, 1f, -0.68f, 1.45f)
                arcTo(10f, 10f, 0f, true, false, 3.05f, 12f)
                curveToRelative(0.45f, -0.28f, 0.94f, -0.51f, 1.46f, -0.68f)
                lineTo(4.5f, 11f)
                close()
                moveTo(13f, 5.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0.1f)
                verticalLineToRelative(6.1f)
                curveToRelative(0.06f, 0.37f, 0.37f, 0.65f, 0.75f, 0.65f)
                horizontalLineToRelative(4.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, -1.5f)
                horizontalLineTo(13f)
                verticalLineTo(5.65f)
                close()
                moveTo(12f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-7.5f, 3f)
                arcTo(0.5f, 0.5f, 0f, false, false, 5f, 20f)
                verticalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                close()
                moveToRelative(4f, 0f)
                arcTo(0.5f, 0.5f, 0f, false, false, 9f, 20f)
                verticalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                close()
            }
        }.build()
        return _ClockPause24!!
    }

@Suppress("ObjectPropertyName")
private var _ClockPause24: ImageVector? = null
