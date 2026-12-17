package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Beaker32: ImageVector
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
                moveTo(12f, 5f)
                verticalLineToRelative(8.44f)
                arcToRelative(4f, 4f, 0f, false, true, -0.71f, 2.28f)
                lineTo(9.7f, 18f)
                horizontalLineToRelative(12.58f)
                lineToRelative(-1.58f, -2.29f)
                arcToRelative(4f, 4f, 0f, false, true, -0.71f, -2.27f)
                verticalLineTo(5f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(11f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(1f)
                close()
                moveToRelative(11.68f, 15f)
                horizontalLineTo(8.32f)
                lineToRelative(-2.74f, 3.96f)
                arcTo(3.21f, 3.21f, 0f, false, false, 8.22f, 29f)
                horizontalLineToRelative(15.56f)
                curveToRelative(2.6f, 0f, 4.11f, -2.9f, 2.64f, -5.04f)
                lineTo(23.68f, 20f)
                close()
            }
        }.build()
        return _Beaker32!!
    }

@Suppress("ObjectPropertyName")
private var _Beaker32: ImageVector? = null
