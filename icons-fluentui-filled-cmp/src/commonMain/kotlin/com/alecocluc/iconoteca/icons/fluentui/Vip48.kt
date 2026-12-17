package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Vip48: ImageVector
    get() {
        if (_Vip48 != null) {
            return _Vip48!!
        }
        _Vip48 = ImageVector.Builder(
            name = "Vip48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(37.75f, 8f)
                curveTo(41.2f, 8f, 44f, 10.8f, 44f, 14.25f)
                verticalLineToRelative(19.5f)
                curveTo(44f, 37.2f, 41.2f, 40f, 37.75f, 40f)
                horizontalLineToRelative(-27.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 4f, 33.75f)
                verticalLineToRelative(-19.5f)
                curveTo(4f, 10.8f, 6.8f, 8f, 10.25f, 8f)
                horizontalLineToRelative(27.5f)
                close()
                moveToRelative(-17.3f, 8.58f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.62f, 0.73f)
                lineTo(15f, 27.39f)
                lineTo(11.17f, 17.3f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.34f, 0.88f)
                lineToRelative(4.66f, 12.27f)
                arcToRelative(1.61f, 1.61f, 0f, false, false, 3.02f, 0f)
                lineToRelative(4.66f, -12.27f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -0.73f, -1.6f)
                close()
                moveToRelative(4.3f, -0.08f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(12.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineToRelative(-12.5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                close()
                moveToRelative(5.5f, 0f)
                arcTo(1.25f, 1.25f, 0f, false, false, 29f, 17.75f)
                verticalLineToRelative(12.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineTo(26.5f)
                horizontalLineToRelative(3f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, -10f)
                horizontalLineToRelative(-4.25f)
                close()
                moveTo(34.5f, 19f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(3f)
                close()
            }
        }.build()
        return _Vip48!!
    }

@Suppress("ObjectPropertyName")
private var _Vip48: ImageVector? = null
