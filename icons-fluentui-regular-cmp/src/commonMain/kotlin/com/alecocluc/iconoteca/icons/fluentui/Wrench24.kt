package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Wrench24: ImageVector
    get() {
        if (_Wrench24 != null) {
            return _Wrench24!!
        }
        _Wrench24 = ImageVector.Builder(
            name = "Wrench24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 7.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 7.66f, -5.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.24f, 1.22f)
                lineTo(16.3f, 6.25f)
                lineToRelative(1.44f, 1.44f)
                lineToRelative(2.59f, -2.59f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.22f, 0.24f)
                arcToRelative(5.49f, 5.49f, 0f, false, true, -6.35f, 7.5f)
                lineToRelative(-8.3f, 8.32f)
                arcToRelative(2.87f, 2.87f, 0f, true, true, -4.07f, -4.06f)
                lineToRelative(8.31f, -8.31f)
                curveToRelative(-0.1f, -0.42f, -0.15f, -0.85f, -0.15f, -1.29f)
                close()
                moveToRelative(5.5f, -4f)
                arcToRelative(4f, 4f, 0f, false, false, -3.8f, 5.27f)
                curveToRelative(0.1f, 0.27f, 0.03f, 0.57f, -0.18f, 0.77f)
                lineTo(3.9f, 18.16f)
                arcToRelative(1.37f, 1.37f, 0f, false, false, 1.94f, 1.94f)
                lineToRelative(8.63f, -8.62f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.27f, 0.76f, -0.18f)
                arcToRelative(4f, 4f, 0f, false, false, 5.25f, -4.22f)
                lineToRelative(-1.85f, 1.85f)
                curveToRelative(-0.48f, 0.48f, -1.28f, 0.48f, -1.76f, 0f)
                lineToRelative(-1.8f, -1.8f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.76f)
                lineToRelative(1.85f, -1.85f)
                arcToRelative(4.06f, 4.06f, 0f, false, false, -0.42f, -0.02f)
                close()
            }
        }.build()
        return _Wrench24!!
    }

@Suppress("ObjectPropertyName")
private var _Wrench24: ImageVector? = null
