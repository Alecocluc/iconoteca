package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DialpadOff24: ImageVector
    get() {
        if (_DialpadOff24 != null) {
            return _DialpadOff24!!
        }
        _DialpadOff24 = ImageVector.Builder(
            name = "DialpadOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(4.5f, 4.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 1.5f, 1.5f)
                lineToRelative(3.5f, 3.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 1.5f, 1.5f)
                lineToRelative(7.5f, 7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveTo(18.25f, 14f)
                curveToRelative(0f, 0.3f, -0.1f, 0.57f, -0.28f, 0.79f)
                lineToRelative(-1.76f, -1.76f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.04f, 0.97f)
                close()
                moveToRelative(-5f, -5f)
                curveToRelative(0f, 0.3f, -0.1f, 0.57f, -0.28f, 0.79f)
                lineToRelative(-1.76f, -1.76f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.04f, 0.97f)
                close()
                moveToRelative(-5f, -5f)
                curveToRelative(0f, 0.3f, -0.1f, 0.58f, -0.28f, 0.79f)
                lineTo(6.21f, 3.03f)
                curveToRelative(0.22f, -0.17f, 0.5f, -0.28f, 0.8f, -0.28f)
                curveToRelative(0.68f, 0f, 1.24f, 0.56f, 1.24f, 1.25f)
                close()
                moveTo(12f, 17.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
                moveToRelative(-5f, -5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
                moveToRelative(10f, -5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
                moveToRelative(-5f, -5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
                moveToRelative(5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
            }
        }.build()
        return _DialpadOff24!!
    }

@Suppress("ObjectPropertyName")
private var _DialpadOff24: ImageVector? = null
