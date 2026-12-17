package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Shapes24: ImageVector
    get() {
        if (_Shapes24 != null) {
            return _Shapes24!!
        }
        _Shapes24 = ImageVector.Builder(
            name = "Shapes24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.75f, 3.5f)
                arcTo(5.25f, 5.25f, 0f, false, false, 8f, 13.95f)
                verticalLineToRelative(1.5f)
                arcTo(6.75f, 6.75f, 0f, true, true, 15.46f, 8f)
                horizontalLineToRelative(-1.51f)
                arcToRelative(5.25f, 5.25f, 0f, false, false, -5.2f, -4.5f)
                close()
                moveToRelative(3.5f, 5.5f)
                arcTo(3.25f, 3.25f, 0f, false, false, 9f, 12.25f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 1.8f, 1.46f, 3.25f, 3.25f, 3.25f)
                horizontalLineToRelative(6.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-6.5f)
                curveTo(22f, 10.45f, 20.54f, 9f, 18.75f, 9f)
                horizontalLineToRelative(-6.5f)
                close()
                moveToRelative(-1.75f, 3.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(6.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-6.5f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-6.5f)
                close()
            }
        }.build()
        return _Shapes24!!
    }

@Suppress("ObjectPropertyName")
private var _Shapes24: ImageVector? = null
