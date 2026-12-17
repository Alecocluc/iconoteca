package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Vip28: ImageVector
    get() {
        if (_Vip28 != null) {
            return _Vip28!!
        }
        _Vip28 = ImageVector.Builder(
            name = "Vip28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.25f, 4f)
                arcTo(3.75f, 3.75f, 0f, false, true, 26f, 7.75f)
                verticalLineToRelative(12.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 22.25f, 24f)
                horizontalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 2f, 20.25f)
                verticalLineTo(7.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5.75f, 4f)
                horizontalLineToRelative(16.5f)
                close()
                moveToRelative(-9.96f, 6.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.98f, 0.4f)
                lineTo(9f, 15.9f)
                lineToRelative(-2.31f, -5.45f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.38f, 0.58f)
                lineToRelative(2.65f, 6.27f)
                arcToRelative(1.13f, 1.13f, 0f, false, false, 2.08f, 0f)
                lineToRelative(2.65f, -6.27f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.4f, -0.98f)
                close()
                moveToRelative(2.46f, -0.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
                moveToRelative(3.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(15.5f)
                horizontalLineToRelative(1.25f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, 0f, -5.5f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(2f, 1.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(19f)
                verticalLineToRelative(-2.5f)
                horizontalLineToRelative(1.25f)
                close()
            }
        }.build()
        return _Vip28!!
    }

@Suppress("ObjectPropertyName")
private var _Vip28: ImageVector? = null
