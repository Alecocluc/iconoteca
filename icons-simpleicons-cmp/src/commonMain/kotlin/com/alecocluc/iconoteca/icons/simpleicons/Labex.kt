package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Labex: ImageVector
    get() {
        if (_Labex != null) {
            return _Labex!!
        }
        _Labex = ImageVector.Builder(
            name = "Labex",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.2f, 0f)
                arcToRelative(1.2f, 1.2f, 0f, false, true, 1.2f, 1.2f)
                verticalLineToRelative(4f)
                arcToRelative(1.2f, 1.2f, 0f, false, true, -1.2f, 1.2f)
                horizontalLineToRelative(-0.402f)
                verticalLineToRelative(1.212f)
                lineToRelative(6.976f, 9.687f)
                arcToRelative(1.2f, 1.2f, 0f, false, true, 0.22f, 0.576f)
                lineTo(24f, 18f)
                verticalLineToRelative(4.8f)
                arcToRelative(1.2f, 1.2f, 0f, false, true, -1.2f, 1.2f)
                horizontalLineTo(1.2f)
                arcTo(1.2f, 1.2f, 0f, false, true, 0f, 22.8f)
                verticalLineTo(18f)
                curveToRelative(0f, -0.252f, 0.08f, -0.497f, 0.226f, -0.701f)
                lineToRelative(6.975f, -9.687f)
                verticalLineTo(6.4f)
                horizontalLineTo(6.8f)
                arcToRelative(1.2f, 1.2f, 0f, false, true, -1.194f, -1.084f)
                lineTo(5.6f, 5.2f)
                verticalLineToRelative(-4f)
                arcTo(1.2f, 1.2f, 0f, false, true, 6.8f, 0f)
                close()
                moveTo(16f, 2.4f)
                horizontalLineTo(8f)
                verticalLineTo(4f)
                horizontalLineToRelative(0.4f)
                arcToRelative(1.2f, 1.2f, 0f, false, true, 1.195f, 1.084f)
                lineToRelative(0.006f, 0.116f)
                verticalLineToRelative(2.703f)
                curveToRelative(0f, 0.315f, -0.1f, 0.622f, -0.283f, 0.877f)
                lineTo(2.4f, 18.386f)
                verticalLineTo(21.6f)
                horizontalLineToRelative(19.2f)
                verticalLineToRelative(-3.213f)
                lineTo(14.681f, 8.78f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.277f, -0.743f)
                lineToRelative(-0.006f, -0.134f)
                verticalLineTo(5.2f)
                arcToRelative(1.2f, 1.2f, 0f, false, true, 1.2f, -1.2f)
                horizontalLineTo(16f)
                close()
                moveToRelative(-0.48f, 14.4f)
                arcToRelative(1.2f, 1.2f, 0f, false, true, 0f, 2.4f)
                horizontalLineToRelative(-2.88f)
                arcToRelative(1.2f, 1.2f, 0f, false, true, 0f, -2.4f)
                close()
                moveToRelative(-6.137f, -4.449f)
                lineToRelative(2.135f, 2.135f)
                arcToRelative(1.2f, 1.2f, 0f, false, true, 0f, 1.697f)
                lineToRelative(-2.135f, 2.135f)
                arcToRelative(1.2f, 1.2f, 0f, true, true, -1.697f, -1.697f)
                lineToRelative(1.286f, -1.286f)
                lineToRelative(-1.286f, -1.286f)
                arcToRelative(1.2f, 1.2f, 0f, false, true, -0.078f, -1.612f)
                lineToRelative(0.078f, -0.086f)
                arcToRelative(1.2f, 1.2f, 0f, false, true, 1.697f, 0f)
            }
        }.build()
        return _Labex!!
    }

@Suppress("ObjectPropertyName")
private var _Labex: ImageVector? = null
