package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Showerhead20: ImageVector
    get() {
        if (_Showerhead20 != null) {
            return _Showerhead20!!
        }
        _Showerhead20 = ImageVector.Builder(
            name = "Showerhead20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15.48f, 2.42f)
                lineToRelative(-1.7f, 1.7f)
                arcToRelative(7.03f, 7.03f, 0f, false, true, 2.06f, 2.02f)
                lineToRelative(1.68f, -1.68f)
                arcToRelative(1.44f, 1.44f, 0f, true, false, -2.04f, -2.04f)
                close()
                moveTo(4.85f, 11.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2f, -2f)
                close()
                moveToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2f, -2f)
                close()
                moveToRelative(2f, 1.3f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(2f, -2f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
                moveToRelative(4.86f, -0.8f)
                arcToRelative(1.46f, 1.46f, 0f, false, false, -0.18f, -0.22f)
                lineTo(5.87f, 6.47f)
                arcToRelative(1.45f, 1.45f, 0f, false, false, -2.05f, 2.05f)
                lineToRelative(7.66f, 7.66f)
                arcToRelative(1.45f, 1.45f, 0f, false, false, 2.23f, -1.82f)
                close()
                moveTo(6.58f, 5.78f)
                arcToRelative(2.46f, 2.46f, 0f, false, false, -0.45f, -0.36f)
                arcToRelative(6f, 6f, 0f, false, true, 8.46f, 8.46f)
                curveToRelative(-0.1f, -0.16f, -0.22f, -0.3f, -0.35f, -0.44f)
                lineTo(6.58f, 5.77f)
                close()
            }
        }.build()
        return _Showerhead20!!
    }

@Suppress("ObjectPropertyName")
private var _Showerhead20: ImageVector? = null
