package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Snooze24: ImageVector
    get() {
        if (_Snooze24 != null) {
            return _Snooze24!!
        }
        _Snooze24 = ImageVector.Builder(
            name = "Snooze24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 12.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.85f, 1.54f)
                lineToRelative(-0.07f, 0.09f)
                lineTo(5.08f, 20f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0.88f)
                verticalLineTo(21f)
                arcToRelative(1f, 1f, 0f, false, true, -0.88f, 1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.85f, -1.53f)
                lineToRelative(0.07f, -0.1f)
                lineToRelative(4.7f, -5.87f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -0.88f)
                verticalLineToRelative(-0.12f)
                arcToRelative(1f, 1f, 0f, false, true, 0.88f, -0.99f)
                horizontalLineTo(9f)
                close()
                moveTo(21f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0.84f, 1.54f)
                lineToRelative(-0.07f, 0.1f)
                lineTo(14.11f, 13f)
                horizontalLineTo(21f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0.88f)
                verticalLineTo(14f)
                arcToRelative(1f, 1f, 0f, false, true, -0.88f, 1f)
                horizontalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, true, -0.84f, -1.54f)
                lineToRelative(0.07f, -0.1f)
                lineTo(18.89f, 4f)
                horizontalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -0.88f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.88f, -1f)
                horizontalLineTo(21f)
                close()
            }
        }.build()
        return _Snooze24!!
    }

@Suppress("ObjectPropertyName")
private var _Snooze24: ImageVector? = null
