package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Vip32: ImageVector
    get() {
        if (_Vip32 != null) {
            return _Vip32!!
        }
        _Vip32 = ImageVector.Builder(
            name = "Vip32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25.5f, 4f)
                arcTo(4.5f, 4.5f, 0f, false, true, 30f, 8.5f)
                verticalLineToRelative(15f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-19f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 23.5f)
                verticalLineToRelative(-15f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 4f)
                horizontalLineToRelative(19f)
                close()
                moveToRelative(-19f, 1f)
                arcTo(3.5f, 3.5f, 0f, false, false, 3f, 8.5f)
                verticalLineToRelative(15f)
                arcTo(3.5f, 3.5f, 0f, false, false, 6.5f, 27f)
                horizontalLineToRelative(19f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineToRelative(-15f)
                arcTo(3.5f, 3.5f, 0f, false, false, 25.5f, 5f)
                horizontalLineToRelative(-19f)
                close()
                moveToRelative(7.03f, 6.32f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.94f, 0.36f)
                lineToRelative(-3.34f, 8.88f)
                arcToRelative(0.67f, 0.67f, 0f, false, true, -1.26f, 0f)
                lineToRelative(-3.34f, -8.88f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.94f, -0.36f)
                lineToRelative(3.03f, 8.08f)
                lineToRelative(3.03f, -8.08f)
                close()
                moveTo(16.5f, 11f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-9f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(6.5f, 0f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, 6f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, -0.5f)
                horizontalLineTo(23f)
                close()
                moveToRelative(-3f, 5f)
                horizontalLineToRelative(3f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(4f)
                close()
            }
        }.build()
        return _Vip32!!
    }

@Suppress("ObjectPropertyName")
private var _Vip32: ImageVector? = null
