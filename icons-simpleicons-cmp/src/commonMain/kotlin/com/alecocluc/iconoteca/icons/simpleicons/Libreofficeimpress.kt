package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Libreofficeimpress: ImageVector
    get() {
        if (_Libreofficeimpress != null) {
            return _Libreofficeimpress!!
        }
        _Libreofficeimpress = ImageVector.Builder(
            name = "Libreofficeimpress",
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
                moveTo(7f, 17f)
                horizontalLineTo(6f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(0f, -2f)
                horizontalLineTo(6f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(0f, -2f)
                horizontalLineTo(6f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(3f, 4f)
                horizontalLineTo(8f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(0f, -2f)
                horizontalLineTo(8f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(0f, -2f)
                horizontalLineTo(8f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(6f, -1f)
                verticalLineToRelative(-1f)
                horizontalLineTo(8f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(2f, 1f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineTo(6f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(12f)
                verticalLineTo(9f)
                close()
                moveToRelative(-4f, 6.707f)
                lineToRelative(1f, 1f)
                lineToRelative(2.207f, -2.207f)
                lineToRelative(-0.707f, -0.707f)
                lineToRelative(-1.5f, 1.5f)
                lineToRelative(-1f, -1f)
                lineToRelative(-2.207f, 2.207f)
                lineToRelative(0.707f, 0.707f)
                lineToRelative(1.5f, -1.5f)
                close()
            }
        }.build()
        return _Libreofficeimpress!!
    }

@Suppress("ObjectPropertyName")
private var _Libreofficeimpress: ImageVector? = null
