package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Dismiss20: ImageVector
    get() {
        if (_Dismiss20 != null) {
            return _Dismiss20!!
        }
        _Dismiss20 = ImageVector.Builder(
            name = "Dismiss20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(3.9f, 4.05f)
                lineToRelative(0.07f, -0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, -0.07f)
                lineToRelative(0.08f, 0.07f)
                lineTo(10f, 8.94f)
                lineToRelative(4.97f, -4.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, -0.07f)
                lineToRelative(0.08f, 0.07f)
                curveToRelative(0.27f, 0.27f, 0.3f, 0.68f, 0.07f, 0.98f)
                lineToRelative(-0.07f, 0.08f)
                lineTo(11.06f, 10f)
                lineToRelative(4.97f, 4.97f)
                curveToRelative(0.27f, 0.27f, 0.3f, 0.68f, 0.07f, 0.98f)
                lineToRelative(-0.07f, 0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, 0.07f)
                lineToRelative(-0.08f, -0.07f)
                lineTo(10f, 11.06f)
                lineToRelative(-4.97f, 4.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, 0.07f)
                lineToRelative(-0.08f, -0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.07f, -0.98f)
                lineToRelative(0.07f, -0.08f)
                lineTo(8.94f, 10f)
                lineTo(3.97f, 5.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.07f, -0.98f)
                lineToRelative(0.07f, -0.08f)
                lineToRelative(-0.07f, 0.08f)
                close()
            }
        }.build()
        return _Dismiss20!!
    }

@Suppress("ObjectPropertyName")
private var _Dismiss20: ImageVector? = null
