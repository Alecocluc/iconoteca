package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Showerhead24: ImageVector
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
                moveTo(21.49f, 4.98f)
                lineTo(19.48f, 7f)
                arcToRelative(9.05f, 9.05f, 0f, false, false, -2.47f, -2.47f)
                lineToRelative(2.01f, -2f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 2.47f, 2.46f)
                close()
                moveTo(5.28f, 13.72f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineToRelative(2f, -2f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
                moveToRelative(2.5f, 3.56f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(2f, -2f)
                close()
                moveToRelative(2.5f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(2f, -2f)
                close()
                moveTo(3.74f, 7.26f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 2.47f, 0f)
                lineToRelative(10.56f, 10.56f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, -2.47f, 2.48f)
                lineTo(3.74f, 9.74f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0f, -2.48f)
                close()
                moveToRelative(3.18f, -0.7f)
                arcToRelative(2.76f, 2.76f, 0f, false, false, -0.43f, -0.36f)
                arcTo(8f, 8f, 0f, false, true, 17.8f, 17.5f)
                curveToRelative(-0.1f, -0.13f, -0.2f, -0.26f, -0.32f, -0.39f)
                lineTo(6.92f, 6.56f)
                close()
            }
        }.build()
        return _Showerhead24!!
    }

@Suppress("ObjectPropertyName")
private var _Showerhead24: ImageVector? = null
