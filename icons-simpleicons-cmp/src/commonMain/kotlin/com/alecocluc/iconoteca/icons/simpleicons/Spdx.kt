package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Spdx: ImageVector
    get() {
        if (_Spdx != null) {
            return _Spdx!!
        }
        _Spdx = ImageVector.Builder(
            name = "Spdx",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0f)
                verticalLineToRelative(24f)
                horizontalLineTo(8.222f)
                lineToRelative(2.089f, -2.373f)
                lineToRelative(2.09f, -2.374f)
                verticalLineTo(13.2f)
                horizontalLineTo(18.978f)
                lineToRelative(2.51f, -2.488f)
                lineTo(24f, 8.223f)
                verticalLineTo(0f)
                horizontalLineTo(12f)
                close()
                moveToRelative(5.2f, 5.2f)
                horizontalLineToRelative(13.791f)
                lineTo(12.2f, 12f)
                curveToRelative(-3.735f, 3.74f, -6.838f, 6.8f, -6.896f, 6.8f)
                curveToRelative(-0.057f, 0f, -0.104f, -3.06f, -0.104f, -6.8f)
                close()
                moveToRelative(8.4f, 8.8f)
                verticalLineToRelative(10f)
                horizontalLineTo(24f)
                verticalLineTo(14f)
                horizontalLineToRelative(-5.2f)
                close()
            }
        }.build()
        return _Spdx!!
    }

@Suppress("ObjectPropertyName")
private var _Spdx: ImageVector? = null
