package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Showerhead24: ImageVector
    get() {
        if (_Showerhead24 != null) {
            return _Showerhead24!!
        }
        _Showerhead24 = ImageVector.Builder(
            name = "Showerhead24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15.6f, 4.86f)
                lineToRelative(2.13f, -2.13f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 3.53f, 3.53f)
                lineToRelative(-2.12f, 2.12f)
                arcToRelative(8f, 8f, 0f, false, true, -1.2f, 8.98f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -4.18f, 2.4f)
                lineToRelative(-9.5f, -9.48f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.36f, -4.2f)
                arcToRelative(8f, 8f, 0f, false, true, 8.98f, -1.22f)
                close()
                moveToRelative(2.71f, 2.23f)
                lineTo(20.2f, 5.2f)
                arcToRelative(1f, 1f, 0f, false, false, -1.41f, -1.4f)
                lineTo(16.9f, 5.67f)
                arcToRelative(8.08f, 8.08f, 0f, false, true, 1.41f, 1.4f)
                close()
                moveTo(5.33f, 7.8f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.4f)
                lineToRelative(9.49f, 9.5f)
                arcToRelative(1f, 1f, 0f, true, false, 1.4f, -1.41f)
                lineTo(6.75f, 7.8f)
                arcToRelative(1f, 1f, 0f, false, false, -1.41f, 0f)
                close()
                moveToRelative(2.45f, 9.47f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(2f, -2f)
                close()
                moveToRelative(2.5f, 1.44f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineToRelative(2f, -2f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
                moveToRelative(-5f, -3.94f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(2f, -2f)
                close()
                moveToRelative(11.82f, 1.26f)
                arcTo(6.5f, 6.5f, 0f, false, false, 7.96f, 6.9f)
                lineToRelative(9.14f, 9.14f)
                close()
            }
        }.build()
        return _Showerhead24!!
    }

@Suppress("ObjectPropertyName")
private var _Showerhead24: ImageVector? = null
