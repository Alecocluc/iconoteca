package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Library24: ImageVector
    get() {
        if (_Library24 != null) {
            return _Library24!!
        }
        _Library24 = ImageVector.Builder(
            name = "Library24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 3f)
                curveTo(6.33f, 3f, 7f, 3.67f, 7f, 4.5f)
                verticalLineToRelative(15f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-2f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 19.5f)
                verticalLineToRelative(-15f)
                curveTo(2f, 3.67f, 2.67f, 3f, 3.5f, 3f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(6f, 0f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(15f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-2f)
                arcTo(1.5f, 1.5f, 0f, false, true, 8f, 19.5f)
                verticalLineToRelative(-15f)
                curveTo(8f, 3.67f, 8.67f, 3f, 9.5f, 3f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(7.28f, 3.12f)
                lineTo(22f, 18.64f)
                curveToRelative(0.21f, 0.8f, -0.27f, 1.62f, -1.07f, 1.83f)
                lineToRelative(-1.88f, 0.48f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.83f, -1.08f)
                lineTo(14f, 7.35f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.08f, -1.82f)
                lineToRelative(1.87f, -0.49f)
                curveToRelative(0.8f, -0.2f, 1.63f, 0.28f, 1.83f, 1.08f)
                close()
            }
        }.build()
        return _Library24!!
    }

@Suppress("ObjectPropertyName")
private var _Library24: ImageVector? = null
