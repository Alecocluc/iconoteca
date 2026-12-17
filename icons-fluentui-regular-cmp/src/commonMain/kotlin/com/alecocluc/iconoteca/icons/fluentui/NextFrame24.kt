package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NextFrame24: ImageVector
    get() {
        if (_NextFrame24 != null) {
            return _NextFrame24!!
        }
        _NextFrame24 = ImageVector.Builder(
            name = "NextFrame24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(16.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(3.75f)
                close()
                moveToRelative(6.24f, -0.44f)
                arcTo(1.75f, 1.75f, 0f, false, false, 9f, 4.75f)
                verticalLineToRelative(14.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 2.75f, 1.43f)
                lineToRelative(10.5f, -7.3f)
                curveToRelative(1f, -0.7f, 1f, -2.19f, -0.01f, -2.88f)
                lineToRelative(-10.5f, -7.2f)
                close()
                moveTo(10.5f, 4.75f)
                curveToRelative(0f, -0.2f, 0.23f, -0.32f, 0.4f, -0.2f)
                lineToRelative(10.49f, 7.19f)
                curveToRelative(0.14f, 0.1f, 0.14f, 0.31f, 0f, 0.41f)
                lineToRelative(-10.5f, 7.3f)
                curveToRelative(-0.16f, 0.12f, -0.39f, 0f, -0.39f, -0.2f)
                verticalLineTo(4.75f)
                close()
            }
        }.build()
        return _NextFrame24!!
    }

@Suppress("ObjectPropertyName")
private var _NextFrame24: ImageVector? = null
