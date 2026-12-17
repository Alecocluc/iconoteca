package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Beaker32: ImageVector
    get() {
        if (_Beaker32 != null) {
            return _Beaker32!!
        }
        _Beaker32 = ImageVector.Builder(
            name = "Beaker32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 5f)
                verticalLineToRelative(8.44f)
                arcToRelative(4f, 4f, 0f, false, false, 0.71f, 2.28f)
                lineToRelative(5.71f, 8.24f)
                arcTo(3.21f, 3.21f, 0f, false, true, 23.78f, 29f)
                horizontalLineTo(8.22f)
                arcToRelative(3.21f, 3.21f, 0f, false, true, -2.64f, -5.04f)
                lineToRelative(5.7f, -8.25f)
                arcToRelative(4f, 4f, 0f, false, false, 0.72f, -2.27f)
                verticalLineTo(5f)
                horizontalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-1f)
                close()
                moveToRelative(-6f, 8.44f)
                arcToRelative(6f, 6f, 0f, false, true, -1.07f, 3.41f)
                lineToRelative(-0.8f, 1.15f)
                horizontalLineToRelative(7.73f)
                lineToRelative(-0.8f, -1.15f)
                arcTo(6f, 6f, 0f, false, true, 18f, 13.44f)
                verticalLineTo(5f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(8.44f)
                close()
                moveToRelative(-3.23f, 6.53f)
                lineTo(7.22f, 25.1f)
                curveToRelative(-0.55f, 0.8f, 0.02f, 1.9f, 1f, 1.9f)
                horizontalLineToRelative(15.56f)
                curveToRelative(0.98f, 0f, 1.55f, -1.1f, 1f, -1.9f)
                lineToRelative(-3.55f, -5.13f)
                arcTo(1f, 1f, 0f, false, true, 21f, 20f)
                horizontalLineTo(11f)
                arcToRelative(1f, 1f, 0f, false, true, -0.23f, -0.03f)
                close()
            }
        }.build()
        return _Beaker32!!
    }

@Suppress("ObjectPropertyName")
private var _Beaker32: ImageVector? = null
