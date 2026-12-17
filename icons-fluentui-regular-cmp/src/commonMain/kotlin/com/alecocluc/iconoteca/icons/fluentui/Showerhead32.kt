package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Showerhead32: ImageVector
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
                moveTo(20.5f, 7.07f)
                arcToRelative(10f, 10f, 0f, false, false, -10.95f, 1.3f)
                arcToRelative(3.12f, 3.12f, 0f, false, false, -3.6f, 5f)
                lineToRelative(12.7f, 12.7f)
                arcToRelative(3.12f, 3.12f, 0f, false, false, 5f, -3.62f)
                arcToRelative(10f, 10f, 0f, false, false, 1.28f, -10.97f)
                lineToRelative(3.15f, -3.15f)
                arcToRelative(3.12f, 3.12f, 0f, true, false, -4.42f, -4.42f)
                lineToRelative(-3.15f, 3.16f)
                close()
                moveToRelative(-9.4f, 2.6f)
                arcTo(8f, 8f, 0f, false, true, 22.32f, 20.9f)
                lineTo(11.1f, 9.68f)
                close()
                moveToRelative(-3.73f, 0.7f)
                curveToRelative(0.42f, -0.43f, 1.1f, -0.44f, 1.54f, -0.04f)
                lineTo(21.7f, 23.1f)
                arcToRelative(1.12f, 1.12f, 0f, false, true, -1.63f, 1.55f)
                lineToRelative(-12.7f, -12.7f)
                arcToRelative(1.12f, 1.12f, 0f, false, true, 0f, -1.6f)
                close()
                moveToRelative(14.86f, -2.2f)
                lineToRelative(2.85f, -2.84f)
                arcToRelative(1.12f, 1.12f, 0f, true, true, 1.58f, 1.59f)
                lineToRelative(-2.84f, 2.84f)
                arcToRelative(10.12f, 10.12f, 0f, false, false, -1.59f, -1.58f)
                close()
                moveTo(7.71f, 19.72f)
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
            }
        }.build()
        return _Showerhead32!!
    }

@Suppress("ObjectPropertyName")
private var _Showerhead32: ImageVector? = null
