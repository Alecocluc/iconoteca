package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Showerhead32: ImageVector
    get() {
        if (_Showerhead32 != null) {
            return _Showerhead32!!
        }
        _Showerhead32 = ImageVector.Builder(
            name = "Showerhead32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(28.38f, 6.62f)
                lineToRelative(-2.89f, 2.89f)
                arcToRelative(11.57f, 11.57f, 0f, false, false, -3f, -3f)
                lineToRelative(2.89f, -2.89f)
                arcToRelative(2.12f, 2.12f, 0f, false, true, 3f, 3f)
                close()
                moveTo(7.7f, 19.71f)
                arcToRelative(1f, 1f, 0f, true, false, -1.42f, -1.42f)
                lineToRelative(-3f, 3f)
                arcToRelative(1f, 1f, 0f, true, false, 1.42f, 1.42f)
                lineToRelative(3f, -3f)
                close()
                moveToRelative(3f, 1.58f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.42f)
                lineToRelative(-3f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, -1.42f)
                lineToRelative(3f, -3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0f)
                close()
                moveToRelative(3f, 4.42f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, -1.42f)
                lineToRelative(-3f, 3f)
                arcToRelative(1f, 1f, 0f, true, false, 1.42f, 1.42f)
                lineToRelative(3f, -3f)
                close()
                moveTo(8.24f, 9.62f)
                arcToRelative(2.13f, 2.13f, 0f, false, false, -2.98f, 3.05f)
                lineToRelative(14.1f, 14.1f)
                arcToRelative(2.13f, 2.13f, 0f, false, false, 3.02f, -3f)
                lineToRelative(-0.01f, -0.02f)
                lineToRelative(-14.1f, -14.1f)
                lineToRelative(-0.03f, -0.03f)
                close()
                moveToRelative(1.1f, -1.03f)
                lineToRelative(-0.03f, -0.02f)
                arcToRelative(10f, 10f, 0f, false, true, 14.12f, 14.12f)
                lineTo(9.33f, 8.6f)
                close()
            }
        }.build()
        return _Showerhead32!!
    }

@Suppress("ObjectPropertyName")
private var _Showerhead32: ImageVector? = null
