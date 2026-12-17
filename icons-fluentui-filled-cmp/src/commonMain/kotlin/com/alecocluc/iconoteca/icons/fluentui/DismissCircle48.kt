package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DismissCircle48: ImageVector
    get() {
        if (_DismissCircle48 != null) {
            return _DismissCircle48!!
        }
        _DismissCircle48 = ImageVector.Builder(
            name = "DismissCircle48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 4f)
                arcToRelative(20f, 20f, 0f, true, true, 0f, 40f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, -40f)
                close()
                moveToRelative(-6.12f, 12.12f)
                lineToRelative(-0.1f, -0.1f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.56f, 0f)
                lineToRelative(-0.1f, 0.1f)
                lineToRelative(-0.1f, 0.1f)
                curveToRelative(-0.36f, 0.45f, -0.36f, 1.1f, 0f, 1.56f)
                lineToRelative(0.1f, 0.1f)
                lineTo(22.23f, 24f)
                lineToRelative(-6.11f, 6.12f)
                lineToRelative(-0.1f, 0.1f)
                curveToRelative(-0.36f, 0.45f, -0.36f, 1.1f, 0f, 1.56f)
                lineToRelative(0.1f, 0.1f)
                lineToRelative(0.1f, 0.1f)
                curveToRelative(0.45f, 0.36f, 1.1f, 0.36f, 1.56f, 0f)
                lineToRelative(0.1f, -0.1f)
                lineTo(24f, 25.77f)
                lineToRelative(6.12f, 6.11f)
                lineToRelative(0.1f, 0.1f)
                curveToRelative(0.45f, 0.36f, 1.1f, 0.36f, 1.56f, 0f)
                lineToRelative(0.1f, -0.1f)
                lineToRelative(0.1f, -0.1f)
                curveToRelative(0.36f, -0.45f, 0.36f, -1.1f, 0f, -1.56f)
                lineToRelative(-0.1f, -0.1f)
                lineTo(25.77f, 24f)
                lineToRelative(6.11f, -6.12f)
                lineToRelative(0.1f, -0.1f)
                curveToRelative(0.36f, -0.45f, 0.36f, -1.1f, 0f, -1.56f)
                lineToRelative(-0.1f, -0.1f)
                lineToRelative(-0.1f, -0.1f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.56f, 0f)
                lineToRelative(-0.1f, 0.1f)
                lineTo(24f, 22.23f)
                lineToRelative(-6.12f, -6.11f)
                lineToRelative(-0.1f, -0.1f)
                lineToRelative(0.1f, 0.1f)
                close()
            }
        }.build()
        return _DismissCircle48!!
    }

@Suppress("ObjectPropertyName")
private var _DismissCircle48: ImageVector? = null
