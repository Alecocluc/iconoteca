package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Code24: ImageVector
    get() {
        if (_Code24 != null) {
            return _Code24!!
        }
        _Code24 = ImageVector.Builder(
            name = "Code24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(8.07f, 18.94f)
                lineToRelative(6.5f, -14.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.4f, 0.52f)
                lineToRelative(-0.04f, 0.1f)
                lineToRelative(-6.5f, 14.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.4f, -0.52f)
                lineToRelative(0.04f, -0.1f)
                lineToRelative(6.5f, -14.5f)
                lineToRelative(-6.5f, 14.5f)
                close()
                moveToRelative(-5.85f, -7.47f)
                lineToRelative(4.25f, -4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.13f, 0.98f)
                lineToRelative(-0.07f, 0.08f)
                lineTo(3.81f, 12f)
                lineToRelative(3.72f, 3.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, 1.13f)
                lineToRelative(-0.08f, -0.07f)
                lineToRelative(-4.25f, -4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.07f, -0.98f)
                lineToRelative(0.07f, -0.08f)
                lineToRelative(4.25f, -4.25f)
                lineToRelative(-4.25f, 4.25f)
                close()
                moveToRelative(14.25f, -4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, -0.07f)
                lineToRelative(0.08f, 0.07f)
                lineToRelative(4.25f, 4.25f)
                curveToRelative(0.27f, 0.27f, 0.3f, 0.68f, 0.07f, 0.98f)
                lineToRelative(-0.07f, 0.08f)
                lineToRelative(-4.25f, 4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.13f, -0.98f)
                lineToRelative(0.07f, -0.08f)
                lineTo(20.19f, 12f)
                lineToRelative(-3.72f, -3.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
            }
        }.build()
        return _Code24!!
    }

@Suppress("ObjectPropertyName")
private var _Code24: ImageVector? = null
