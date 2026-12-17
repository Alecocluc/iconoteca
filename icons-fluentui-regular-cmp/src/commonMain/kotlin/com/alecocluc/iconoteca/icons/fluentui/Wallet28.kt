package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Wallet28: ImageVector
    get() {
        if (_Wallet28 != null) {
            return _Wallet28!!
        }
        _Wallet28 = ImageVector.Builder(
            name = "Wallet28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.75f, 16f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2.5f)
                close()
                moveTo(3f, 5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5.75f, 3f)
                horizontalLineToRelative(13.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 22f, 5.75f)
                verticalLineToRelative(1.26f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.5f, 3.74f)
                verticalLineToRelative(10.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 21.75f, 25f)
                horizontalLineToRelative(-15f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 21.25f)
                verticalLineTo(6f)
                horizontalLineToRelative(0.01f)
                lineTo(3f, 5.75f)
                close()
                moveTo(21.75f, 8.5f)
                horizontalLineTo(4.5f)
                verticalLineToRelative(12.75f)
                curveToRelative(0f, 1.24f, 1.01f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(15f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-10.5f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                close()
                moveTo(20.5f, 5.75f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(5.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineTo(20.5f)
                verticalLineTo(5.75f)
                close()
            }
        }.build()
        return _Wallet28!!
    }

@Suppress("ObjectPropertyName")
private var _Wallet28: ImageVector? = null
