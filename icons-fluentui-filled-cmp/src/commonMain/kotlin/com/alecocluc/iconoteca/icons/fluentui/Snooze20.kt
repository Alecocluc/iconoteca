package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Snooze20: ImageVector
    get() {
        if (_Snooze20 != null) {
            return _Snooze20!!
        }
        _Snooze20 = ImageVector.Builder(
            name = "Snooze20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.75f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.88f)
                lineToRelative(-4.45f, 5.27f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.57f, 1.23f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3.88f)
                lineToRelative(4.45f, -5.27f)
                arcTo(0.75f, 0.75f, 0f, false, false, 16.25f, 4f)
                horizontalLineToRelative(-5.5f)
                close()
                moveToRelative(-7f, 6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1.97f)
                lineToRelative(-2.56f, 3.29f)
                arcTo(0.75f, 0.75f, 0f, false, false, 3.75f, 16f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(5.28f)
                lineToRelative(2.56f, -3.29f)
                arcTo(0.75f, 0.75f, 0f, false, false, 7.25f, 10f)
                horizontalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _Snooze20!!
    }

@Suppress("ObjectPropertyName")
private var _Snooze20: ImageVector? = null
