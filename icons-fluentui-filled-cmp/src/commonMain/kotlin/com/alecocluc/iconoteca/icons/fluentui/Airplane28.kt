package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Airplane28: ImageVector
    get() {
        if (_Airplane28 != null) {
            return _Airplane28!!
        }
        _Airplane28 = ImageVector.Builder(
            name = "Airplane28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.3f, 2f)
                curveToRelative(-0.78f, 0f, -1.37f, 0.68f, -1.28f, 1.44f)
                lineToRelative(1f, 8.14f)
                lineToRelative(-2.7f, 0.14f)
                lineToRelative(-1.65f, -2.88f)
                curveTo(7.37f, 8.32f, 6.8f, 8f, 6.2f, 8f)
                curveTo(5.54f, 8f, 5f, 8.54f, 5f, 9.21f)
                verticalLineToRelative(2.74f)
                lineTo(3.98f, 12f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                lineToRelative(1.02f, 0.05f)
                verticalLineToRelative(2.74f)
                curveToRelative(0f, 0.67f, 0.54f, 1.21f, 1.21f, 1.21f)
                curveToRelative(0.6f, 0f, 1.16f, -0.32f, 1.46f, -0.84f)
                lineToRelative(1.64f, -2.88f)
                lineToRelative(2.7f, 0.14f)
                lineToRelative(-1f, 8.14f)
                curveToRelative(-0.08f, 0.77f, 0.51f, 1.44f, 1.28f, 1.44f)
                curveToRelative(0.72f, 0f, 1.37f, -0.42f, 1.66f, -1.07f)
                lineToRelative(3.69f, -8.21f)
                curveToRelative(1.78f, 0.1f, 3.58f, 0.28f, 5.36f, 0.28f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                curveToRelative(-1.78f, 0f, -3.58f, 0.19f, -5.36f, 0.28f)
                lineToRelative(-3.69f, -8.2f)
                arcTo(1.82f, 1.82f, 0f, false, false, 12.3f, 2f)
                close()
            }
        }.build()
        return _Airplane28!!
    }

@Suppress("ObjectPropertyName")
private var _Airplane28: ImageVector? = null
