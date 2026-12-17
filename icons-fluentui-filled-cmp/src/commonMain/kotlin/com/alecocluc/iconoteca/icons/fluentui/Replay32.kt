package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Replay32: ImageVector
    get() {
        if (_Replay32 != null) {
            return _Replay32!!
        }
        _Replay32 = ImageVector.Builder(
            name = "Replay32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.06f, 8f)
                arcToRelative(12f, 12f, 0f, true, true, -3.03f, 7.16f)
                curveTo(4.07f, 14.55f, 3.6f, 14f, 3f, 14f)
                curveToRelative(-0.5f, 0f, -0.91f, 0.36f, -0.95f, 0.85f)
                arcTo(14f, 14f, 0f, true, false, 6f, 6.2f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(7.06f)
                close()
                moveToRelative(7.93f, 2.27f)
                arcTo(2f, 2f, 0f, false, false, 12f, 12f)
                verticalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 3f, 1.73f)
                lineToRelative(6.99f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -3.47f)
                lineToRelative(-7f, -4f)
                close()
            }
        }.build()
        return _Replay32!!
    }

@Suppress("ObjectPropertyName")
private var _Replay32: ImageVector? = null
