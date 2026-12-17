package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Siyuan: ImageVector
    get() {
        if (_Siyuan != null) {
            return _Siyuan!!
        }
        _Siyuan = ImageVector.Builder(
            name = "Siyuan",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(0f, 8.455f)
                lineToRelative(6.818f, -6.819f)
                lineTo(12f, 6.818f)
                lineToRelative(5.182f, -5.182f)
                lineTo(24f, 8.455f)
                verticalLineToRelative(13.909f)
                lineToRelative(-6.818f, -6.819f)
                verticalLineToRelative(-2.314f)
                lineToRelative(5.182f, 5.182f)
                verticalLineToRelative(-9.28f)
                lineTo(17.182f, 3.95f)
                verticalLineToRelative(11.594f)
                lineTo(12f, 20.727f)
                lineToRelative(-5.182f, -5.182f)
                verticalLineToRelative(-2.314f)
                lineTo(12f, 18.413f)
                verticalLineToRelative(-9.28f)
                lineTo(6.818f, 3.95f)
                verticalLineToRelative(11.594f)
                lineTo(0f, 22.364f)
                close()
            }
        }.build()
        return _Siyuan!!
    }

@Suppress("ObjectPropertyName")
private var _Siyuan: ImageVector? = null
