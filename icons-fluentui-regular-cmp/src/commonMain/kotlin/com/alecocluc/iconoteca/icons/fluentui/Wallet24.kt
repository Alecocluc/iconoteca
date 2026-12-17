package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Wallet24: ImageVector
    get() {
        if (_Wallet24 != null) {
            return _Wallet24!!
        }
        _Wallet24 = ImageVector.Builder(
            name = "Wallet24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 13.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveTo(3f, 5f)
                horizontalLineToRelative(0.01f)
                curveToRelative(0.13f, -1.12f, 1.08f, -2f, 2.24f, -2f)
                horizontalLineToRelative(11.5f)
                curveTo(17.99f, 3f, 19f, 4f, 19f, 5.25f)
                verticalLineToRelative(0.84f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 2.5f, 3.16f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-12f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(5f)
                close()
                moveToRelative(15.25f, 2.5f)
                horizontalLineTo(4.5f)
                verticalLineToRelative(10.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(12f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-8.5f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                close()
                moveTo(17.5f, 6f)
                verticalLineToRelative(-0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(17.5f)
                close()
            }
        }.build()
        return _Wallet24!!
    }

@Suppress("ObjectPropertyName")
private var _Wallet24: ImageVector? = null
