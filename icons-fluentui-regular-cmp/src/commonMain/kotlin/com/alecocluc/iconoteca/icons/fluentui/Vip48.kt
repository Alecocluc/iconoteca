package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Vip48: ImageVector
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
                moveToRelative(-27.5f, 2.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineToRelative(19.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineToRelative(27.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, -3.75f)
                verticalLineToRelative(-19.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineToRelative(-27.5f)
                close()
                moveToRelative(8.58f, 6.8f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.34f, 0.9f)
                lineTo(16.5f, 30.45f)
                arcToRelative(1.61f, 1.61f, 0f, false, true, -3.02f, 0f)
                lineTo(8.83f, 18.19f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.34f, -0.88f)
                lineTo(15f, 27.39f)
                lineToRelative(3.83f, -10.08f)
                close()
                moveToRelative(5.92f, -0.8f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(12.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineToRelative(-12.5f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                close()
                moveToRelative(9.75f, 0f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, 10f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(3.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineToRelative(-12.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.25f, -1.25f)
                horizontalLineToRelative(4.25f)
                close()
                moveToRelative(-3f, 7.5f)
                horizontalLineToRelative(3f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(5f)
                close()
            }
        }.build()
        return _Vip48!!
    }

@Suppress("ObjectPropertyName")
private var _Vip48: ImageVector? = null
