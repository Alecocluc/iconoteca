package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Vip28: ImageVector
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
                moveTo(5.75f, 5.5f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 1.24f, 1.01f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(16.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(7.75f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(5.75f)
                close()
                moveToRelative(5.56f, 4.96f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.38f, 0.58f)
                lineToRelative(-2.65f, 6.27f)
                arcToRelative(1.13f, 1.13f, 0f, false, true, -2.08f, 0f)
                lineToRelative(-2.65f, -6.27f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.38f, -0.58f)
                lineTo(9f, 15.9f)
                lineToRelative(2.31f, -5.45f)
                close()
                moveToRelative(3.44f, -0.46f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-6.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(5.5f, 0f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, 0f, 5.5f)
                horizontalLineTo(19f)
                verticalLineToRelative(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.75f, -0.75f)
                horizontalLineToRelative(2f)
                close()
                moveTo(19f, 14f)
                horizontalLineToRelative(1.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(19f)
                verticalLineTo(14f)
                close()
            }
        }.build()
        return _Vip28!!
    }

@Suppress("ObjectPropertyName")
private var _Vip28: ImageVector? = null
