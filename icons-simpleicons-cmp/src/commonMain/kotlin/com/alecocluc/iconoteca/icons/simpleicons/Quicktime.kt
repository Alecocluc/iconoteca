package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Quicktime: ImageVector
    get() {
        if (_Quicktime != null) {
            return _Quicktime!!
        }
        _Quicktime = ImageVector.Builder(
            name = "Quicktime",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.002f, 0f)
                arcToRelative(11.998f, 12f, 0f, true, false, 6.629f, 22f)
                lineToRelative(1.98f, 1.97f)
                horizontalLineToRelative(3.139f)
                lineToRelative(0.25f, -0.25f)
                verticalLineToRelative(-3.15f)
                lineToRelative(-2f, -1.98f)
                arcTo(11.938f, 11.94f, 0f, false, false, 24f, 12f)
                arcTo(11.998f, 12f, 0f, false, false, 12.002f, 0f)
                moveToRelative(0f, 4.2f)
                arcToRelative(7.799f, 7.8f, 0f, false, true, 6.949f, 11.33f)
                lineToRelative(-5.25f, -5.26f)
                arcToRelative(2.404f, 2.404f, 0f, true, false, -3.4f, 3.4f)
                lineToRelative(5.27f, 5.26f)
                arcToRelative(7.759f, 7.76f, 0f, false, true, -3.57f, 0.87f)
                arcToRelative(7.799f, 7.8f, 0f, false, true, 0f, -15.6f)
                close()
            }
        }.build()
        return _Quicktime!!
    }

@Suppress("ObjectPropertyName")
private var _Quicktime: ImageVector? = null
