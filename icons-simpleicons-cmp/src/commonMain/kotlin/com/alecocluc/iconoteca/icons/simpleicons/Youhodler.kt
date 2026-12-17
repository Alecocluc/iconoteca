package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Youhodler: ImageVector
    get() {
        if (_Youhodler != null) {
            return _Youhodler!!
        }
        _Youhodler = ImageVector.Builder(
            name = "Youhodler",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.727f, 15.273f)
                lineTo(1.091f, 13.091f)
                lineTo(1.091f, 4.364f)
                lineTo(8.364f, 0f)
                lineTo(12f, 2.182f)
                lineTo(15.636f, 0f)
                lineTo(22.909f, 4.364f)
                lineTo(22.909f, 13.091f)
                lineTo(19.273f, 15.273f)
                lineTo(19.273f, 19.636f)
                lineTo(12f, 24f)
                lineTo(4.727f, 19.636f)
                lineTo(4.727f, 15.273f)
                close()
                moveTo(12f, 19.636f)
                lineTo(14.422f, 18.182f)
                lineTo(14.422f, 12.364f)
                lineTo(19.273f, 9.455f)
                lineTo(19.273f, 6.545f)
                lineTo(16.85f, 5.092f)
                lineTo(12f, 8f)
                lineTo(7.15f, 5.092f)
                lineTo(4.727f, 6.545f)
                lineTo(4.727f, 9.455f)
                lineTo(9.578f, 12.364f)
                lineTo(9.578f, 18.182f)
                lineTo(12f, 19.636f)
                close()
            }
        }.build()
        return _Youhodler!!
    }

@Suppress("ObjectPropertyName")
private var _Youhodler: ImageVector? = null
