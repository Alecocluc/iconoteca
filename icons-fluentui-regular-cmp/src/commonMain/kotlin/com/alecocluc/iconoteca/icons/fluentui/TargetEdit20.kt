package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TargetEdit20: ImageVector
    get() {
        if (_TargetEdit20 != null) {
            return _TargetEdit20!!
        }
        _TargetEdit20 = ImageVector.Builder(
            name = "TargetEdit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 11.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveTo(5f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 10f, -0.06f)
                lineToRelative(-1.15f, 1.15f)
                arcToRelative(4f, 4f, 0f, true, false, -2.76f, 2.76f)
                lineToRelative(-0.82f, 0.82f)
                curveToRelative(-0.1f, 0.1f, -0.2f, 0.21f, -0.29f, 0.33f)
                arcTo(5f, 5f, 0f, false, true, 5f, 10f)
                close()
                moveToRelative(5f, -7f)
                arcToRelative(7f, 7f, 0f, false, true, 6.93f, 6f)
                curveToRelative(0.34f, -0.02f, 0.69f, 0.02f, 1.02f, 0.12f)
                arcToRelative(8f, 8f, 0f, true, false, -8.94f, 8.82f)
                curveToRelative(0f, -0.1f, 0.02f, -0.2f, 0.05f, -0.29f)
                lineToRelative(0.17f, -0.7f)
                arcTo(7f, 7f, 0f, false, true, 10f, 3f)
                close()
                moveToRelative(0.98f, 12.38f)
                lineToRelative(4.83f, -4.83f)
                arcToRelative(1.87f, 1.87f, 0f, false, true, 2.64f, 2.64f)
                lineToRelative(-4.83f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -1.02f, 0.58f)
                lineToRelative(-1.5f, 0.37f)
                arcToRelative(0.89f, 0.89f, 0f, false, true, -1.07f, -1.08f)
                lineToRelative(0.37f, -1.5f)
                curveToRelative(0.1f, -0.38f, 0.3f, -0.73f, 0.58f, -1.01f)
                close()
            }
        }.build()
        return _TargetEdit20!!
    }

@Suppress("ObjectPropertyName")
private var _TargetEdit20: ImageVector? = null
