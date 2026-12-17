package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.DismissCircle32: ImageVector
    get() {
        if (_DismissCircle32 != null) {
            return _DismissCircle32!!
        }
        _DismissCircle32 = ImageVector.Builder(
            name = "DismissCircle32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.15f, 10.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineTo(15.29f, 16f)
                lineToRelative(-5.14f, 5.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineTo(16f, 16.71f)
                lineToRelative(5.15f, 5.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(16.71f, 16f)
                lineToRelative(5.14f, -5.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(16f, 15.29f)
                lineToRelative(-5.15f, -5.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                close()
                moveTo(2f, 16f)
                arcToRelative(14f, 14f, 0f, true, true, 28f, 0f)
                arcToRelative(14f, 14f, 0f, false, true, -28f, 0f)
                close()
                moveTo(16f, 3f)
                arcToRelative(13f, 13f, 0f, true, false, 0f, 26f)
                arcToRelative(13f, 13f, 0f, false, false, 0f, -26f)
                close()
            }
        }.build()
        return _DismissCircle32!!
    }

@Suppress("ObjectPropertyName")
private var _DismissCircle32: ImageVector? = null
