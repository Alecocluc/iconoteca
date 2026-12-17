package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Astral: ImageVector
    get() {
        if (_Astral != null) {
            return _Astral!!
        }
        _Astral = ImageVector.Builder(
            name = "Astral",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.44f, 0f)
                curveTo(0.6422f, 0f, 0f, 0.6422f, 0f, 1.44f)
                verticalLineToRelative(21.12f)
                curveTo(0f, 23.3578f, 0.6422f, 24f, 1.44f, 24f)
                horizontalLineToRelative(21.12f)
                curveToRelative(0.7978f, 0f, 1.44f, -0.6422f, 1.44f, -1.44f)
                verticalLineTo(1.44f)
                curveTo(24f, 0.6422f, 23.3578f, 0f, 22.56f, 0f)
                close()
                moveToRelative(4.7998f, 4.8f)
                horizontalLineToRelative(11.5199f)
                curveToRelative(0.7953f, 0f, 1.44f, 0.6447f, 1.44f, 1.44f)
                verticalLineTo(19.2f)
                horizontalLineToRelative(-6.624f)
                verticalLineToRelative(-4.32f)
                horizontalLineToRelative(-1.152f)
                verticalLineToRelative(4.32f)
                horizontalLineTo(4.8f)
                verticalLineTo(6.24f)
                curveToRelative(0f, -0.7953f, 0.6446f, -1.44f, 1.4398f, -1.44f)
                moveToRelative(4.032f, 5.472f)
                verticalLineToRelative(1.152f)
                horizontalLineToRelative(3.456f)
                verticalLineToRelative(-1.152f)
                close()
            }
        }.build()
        return _Astral!!
    }

@Suppress("ObjectPropertyName")
private var _Astral: ImageVector? = null
