package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Gesture24: ImageVector
    get() {
        if (_Gesture24 != null) {
            return _Gesture24!!
        }
        _Gesture24 = ImageVector.Builder(
            name = "Gesture24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.75f, 17.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(3f, -13.5f)
                horizontalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineToRelative(-6.6f)
                lineToRelative(9.77f, 3.8f)
                curveToRelative(0.57f, 0.22f, 0.64f, 0.98f, 0.16f, 1.31f)
                lineToRelative(-0.1f, 0.06f)
                lineTo(6.1f, 17.93f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.76f, -1.3f)
                lineToRelative(0.09f, -0.04f)
                lineToRelative(12.97f, -6.5f)
                lineTo(6.48f, 5.45f)
                curveToRelative(-0.74f, -0.28f, -0.58f, -1.35f, 0.16f, -1.44f)
                horizontalLineToRelative(10.61f)
                horizontalLineToRelative(-10.5f)
                close()
                moveToRelative(13f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
            }
        }.build()
        return _Gesture24!!
    }

@Suppress("ObjectPropertyName")
private var _Gesture24: ImageVector? = null
