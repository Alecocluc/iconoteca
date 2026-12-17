package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Wallet24: ImageVector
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
                moveTo(3f, 5f)
                verticalLineToRelative(12.75f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(12f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-8.5f)
                arcTo(3.25f, 3.25f, 0f, false, false, 19f, 6.09f)
                verticalLineToRelative(-0.84f)
                curveTo(19f, 4.01f, 18f, 3f, 16.75f, 3f)
                horizontalLineTo(5.25f)
                curveToRelative(-1.16f, 0f, -2.11f, 0.88f, -2.24f, 2f)
                horizontalLineTo(3f)
                close()
                moveToRelative(2.25f, 1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(6f)
                horizontalLineTo(5.25f)
                close()
                moveToRelative(11f, 7f)
                horizontalLineToRelative(2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
            }
        }.build()
        return _Wallet24!!
    }

@Suppress("ObjectPropertyName")
private var _Wallet24: ImageVector? = null
