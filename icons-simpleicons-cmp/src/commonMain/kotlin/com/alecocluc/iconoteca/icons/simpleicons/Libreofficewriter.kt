package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Libreofficewriter: ImageVector
    get() {
        if (_Libreofficewriter != null) {
            return _Libreofficewriter!!
        }
        _Libreofficewriter = ImageVector.Builder(
            name = "Libreofficewriter",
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
                moveToRelative(0f, 9f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.662f, -1.338f, 3f, -3f, 3f)
                horizontalLineTo(5f)
                curveToRelative(-1.662f, 0f, -3f, -1.338f, -3f, -3f)
                verticalLineTo(3f)
                curveToRelative(0f, -1.662f, 1.338f, -3f, 3f, -3f)
                horizontalLineToRelative(8f)
                lineToRelative(9f, 9f)
                close()
                moveTo(6f, 10f)
                horizontalLineToRelative(5f)
                verticalLineTo(9f)
                horizontalLineTo(6f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(0f, 2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-1f)
                horizontalLineTo(6f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(0f, 2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-1f)
                horizontalLineTo(6f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(5f, 3f)
                horizontalLineTo(6f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(7f, -2f)
                horizontalLineTo(6f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(0f, -6f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(6f)
                verticalLineTo(9f)
                close()
                moveToRelative(-1.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveTo(14f, 11f)
                lineToRelative(-1f, 2f)
                horizontalLineToRelative(3f)
                lineToRelative(-2f, -2f)
                close()
            }
        }.build()
        return _Libreofficewriter!!
    }

@Suppress("ObjectPropertyName")
private var _Libreofficewriter: ImageVector? = null
