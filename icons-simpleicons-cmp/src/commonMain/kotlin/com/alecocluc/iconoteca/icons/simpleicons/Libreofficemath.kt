package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Libreofficemath: ImageVector
    get() {
        if (_Libreofficemath != null) {
            return _Libreofficemath!!
        }
        _Libreofficemath = ImageVector.Builder(
            name = "Libreofficemath",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 0f)
                verticalLineToRelative(7f)
                lineToRelative(-7f, -7f)
                horizontalLineToRelative(7f)
                close()
                moveToRelative(-9f, 0f)
                lineToRelative(9f, 9f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.662f, -1.338f, 3f, -3f, 3f)
                horizontalLineTo(5f)
                curveToRelative(-1.662f, 0f, -3f, -1.338f, -3f, -3f)
                verticalLineTo(3f)
                curveToRelative(0f, -1.662f, 1.338f, -3f, 3f, -3f)
                horizontalLineToRelative(8f)
                close()
                moveTo(8f, 17f)
                horizontalLineTo(6f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(5f, 0f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(2.293f, -1.293f)
                arcToRelative(1f, 1f, 0f, false, false, 1.414f, -1.414f)
                lineToRelative(-0.793f, -0.793f)
                lineToRelative(0.793f, -0.793f)
                arcToRelative(1f, 1f, 0f, false, false, -1.414f, -1.414f)
                lineToRelative(-0.793f, 0.793f)
                lineToRelative(-0.793f, -0.793f)
                arcToRelative(1f, 1f, 0f, true, false, -1.414f, 1.414f)
                lineToRelative(0.793f, 0.793f)
                lineToRelative(-0.793f, 0.793f)
                arcToRelative(1f, 1f, 0f, false, false, 1.414f, 1.414f)
                lineToRelative(0.793f, -0.793f)
                lineToRelative(0.793f, 0.793f)
                close()
                moveTo(18f, 17f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(0f, -8f)
                horizontalLineTo(9.862f)
                lineTo(8f, 13.653f)
                lineTo(7.338f, 12f)
                horizontalLineTo(6f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(0.662f)
                lineTo(8f, 16.347f)
                lineTo(10.539f, 10f)
                horizontalLineTo(18f)
                verticalLineTo(9f)
                close()
            }
        }.build()
        return _Libreofficemath!!
    }

@Suppress("ObjectPropertyName")
private var _Libreofficemath: ImageVector? = null
