package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DialpadOff24: ImageVector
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
                arcToRelative(1.5f, 1.5f, 0f, true, false, 1.76f, 1.76f)
                lineToRelative(3.24f, 3.24f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 1.75f, 1.75f)
                lineToRelative(7.25f, 7.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveTo(18.5f, 14.25f)
                curveToRelative(0f, 0.3f, -0.1f, 0.58f, -0.25f, 0.82f)
                lineToRelative(-2.07f, -2.08f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.32f, 1.26f)
                close()
                moveToRelative(-5f, -5f)
                curveToRelative(0f, 0.3f, -0.09f, 0.59f, -0.25f, 0.82f)
                lineTo(11.18f, 8f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.32f, 1.25f)
                close()
                moveToRelative(-5f, -5f)
                curveToRelative(0f, 0.3f, -0.09f, 0.59f, -0.24f, 0.83f)
                lineTo(6.18f, 3f)
                arcTo(1.5f, 1.5f, 0f, false, true, 8.5f, 4.25f)
                close()
                moveToRelative(3.5f, 13.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
                moveToRelative(-5f, -5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
                moveToRelative(10f, -5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
                moveToRelative(-5f, -5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
                moveToRelative(5f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
            }
        }.build()
        return _DialpadOff24!!
    }

@Suppress("ObjectPropertyName")
private var _DialpadOff24: ImageVector? = null
