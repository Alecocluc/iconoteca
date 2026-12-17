package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Pill20: ImageVector
    get() {
        if (_Pill20 != null) {
            return _Pill20!!
        }
        _Pill20 = ImageVector.Builder(
            name = "Pill20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.85f, 13.15f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-1.5f, 1.5f)
                curveToRelative(-0.74f, 0.75f, -1.95f, 0.75f, -2.7f, 0f)
                arcTo(0.5f, 0.5f, 0f, false, true, 5f, 14.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.35f, 0.15f)
                curveToRelative(0.36f, 0.35f, 0.94f, 0.35f, 1.3f, 0f)
                lineToRelative(1.5f, -1.5f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
                moveToRelative(2.3f, -10f)
                arcToRelative(4.04f, 4.04f, 0f, true, true, 5.7f, 5.7f)
                lineToRelative(-8f, 8f)
                arcToRelative(4.04f, 4.04f, 0f, true, true, -5.7f, -5.7f)
                lineToRelative(8f, -8f)
                close()
                moveToRelative(5f, 0.7f)
                arcToRelative(3.04f, 3.04f, 0f, false, false, -4.3f, 0f)
                lineTo(8.21f, 7.5f)
                lineToRelative(4.29f, 4.3f)
                lineToRelative(3.65f, -3.65f)
                arcToRelative(3.04f, 3.04f, 0f, false, false, 0f, -4.3f)
                close()
                moveToRelative(-4.36f, 8.65f)
                lineTo(7.5f, 8.2f)
                lineToRelative(-3.65f, 3.65f)
                arcToRelative(3.04f, 3.04f, 0f, false, false, 4.3f, 4.3f)
                lineToRelative(3.64f, -3.65f)
                close()
            }
        }.build()
        return _Pill20!!
    }

@Suppress("ObjectPropertyName")
private var _Pill20: ImageVector? = null
