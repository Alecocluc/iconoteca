package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Fonoma: ImageVector
    get() {
        if (_Fonoma != null) {
            return _Fonoma!!
        }
        _Fonoma = ImageVector.Builder(
            name = "Fonoma",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.706f, 21.919f)
                arcToRelative(4.295f, 4.295f, 0f, false, false, 4.293f, -4.296f)
                arcToRelative(4.295f, 4.295f, 0f, true, false, -4.293f, 4.296f)
                close()
                moveTo(4.296f, 10.672f)
                arcToRelative(4.295f, 4.295f, 0f, false, false, 4.293f, -4.295f)
                arcToRelative(4.295f, 4.295f, 0f, true, false, -4.294f, 4.295f)
                close()
                moveToRelative(10.412f, 0f)
                horizontalLineToRelative(4.975f)
                arcToRelative(4.277f, 4.277f, 0f, false, false, 4.293f, -4.295f)
                arcToRelative(4.277f, 4.277f, 0f, false, false, -4.293f, -4.296f)
                horizontalLineToRelative(-4.975f)
                arcToRelative(4.277f, 4.277f, 0f, false, false, -4.294f, 4.296f)
                arcToRelative(4.277f, 4.277f, 0f, false, false, 4.294f, 4.295f)
                close()
                moveTo(4.295f, 21.92f)
                horizontalLineToRelative(4.976f)
                arcToRelative(4.277f, 4.277f, 0f, false, false, 4.293f, -4.296f)
                arcToRelative(4.277f, 4.277f, 0f, false, false, -4.293f, -4.295f)
                horizontalLineTo(4.295f)
                arcToRelative(4.277f, 4.277f, 0f, false, false, -4.293f, 4.295f)
                curveToRelative(0.068f, 2.318f, 1.976f, 4.296f, 4.293f, 4.296f)
                close()
            }
        }.build()
        return _Fonoma!!
    }

@Suppress("ObjectPropertyName")
private var _Fonoma: ImageVector? = null
