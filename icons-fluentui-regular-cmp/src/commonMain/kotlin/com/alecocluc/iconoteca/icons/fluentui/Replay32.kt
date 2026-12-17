package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Replay32: ImageVector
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
                moveTo(16f, 4f)
                curveToRelative(-3.55f, 0f, -6.75f, 1.54f, -8.94f, 4f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                verticalLineToRelative(2.2f)
                arcToRelative(14f, 14f, 0f, true, true, -3.95f, 8.65f)
                arcTo(0.94f, 0.94f, 0f, false, true, 3f, 14f)
                curveToRelative(0.6f, 0f, 1.07f, 0.55f, 1.03f, 1.16f)
                lineTo(4f, 16f)
                arcTo(12f, 12f, 0f, true, false, 16f, 4f)
                close()
                moveToRelative(-1f, 6.27f)
                arcTo(2f, 2f, 0f, false, false, 12f, 12f)
                verticalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 3f, 1.73f)
                lineToRelative(6.99f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -3.47f)
                lineToRelative(-7f, -4f)
                close()
                moveTo(14f, 12f)
                lineToRelative(7f, 4f)
                lineToRelative(-7f, 4f)
                verticalLineToRelative(-8f)
                close()
            }
        }.build()
        return _Replay32!!
    }

@Suppress("ObjectPropertyName")
private var _Replay32: ImageVector? = null
