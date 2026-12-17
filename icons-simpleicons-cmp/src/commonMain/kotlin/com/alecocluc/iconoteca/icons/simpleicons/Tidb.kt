package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Tidb: ImageVector
    get() {
        if (_Tidb != null) {
            return _Tidb!!
        }
        _Tidb = ImageVector.Builder(
            name = "Tidb",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                lineTo(1.609f, 6.001f)
                verticalLineToRelative(11.998f)
                lineTo(11.999f, 24f)
                lineToRelative(10.393f, -6.001f)
                verticalLineTo(6.001f)
                close()
                moveTo(8.535f, 17.999f)
                verticalLineToRelative(-7.998f)
                lineTo(5.07f, 12f)
                verticalLineTo(8f)
                lineTo(12f, 4f)
                lineToRelative(3.462f, 2f)
                lineToRelative(-3.464f, 2.001f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(6.93f, 0f)
                verticalLineToRelative(-7.997f)
                lineToRelative(3.464f, -2f)
                verticalLineToRelative(7.997f)
                close()
            }
        }.build()
        return _Tidb!!
    }

@Suppress("ObjectPropertyName")
private var _Tidb: ImageVector? = null
