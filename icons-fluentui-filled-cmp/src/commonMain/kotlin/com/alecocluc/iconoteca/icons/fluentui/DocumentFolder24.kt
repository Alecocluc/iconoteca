package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentFolder24: ImageVector
    get() {
        if (_DocumentFolder24 != null) {
            return _DocumentFolder24!!
        }
        _DocumentFolder24 = ImageVector.Builder(
            name = "DocumentFolder24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.5f, 6.75f)
                verticalLineTo(4.63f)
                curveToRelative(0.87f, 0.3f, 1.5f, 1.14f, 1.5f, 2.12f)
                verticalLineToRelative(7.5f)
                curveToRelative(-0.38f, -0.16f, -0.8f, -0.25f, -1.25f, -0.25f)
                horizontalLineToRelative(-0.25f)
                verticalLineTo(6.75f)
                close()
                moveTo(4f, 4.25f)
                verticalLineToRelative(3f)
                curveToRelative(0.38f, -0.16f, 0.8f, -0.25f, 1.25f, -0.25f)
                horizontalLineTo(8.1f)
                curveToRelative(0.9f, 0f, 1.76f, 0.38f, 2.38f, 1.04f)
                lineTo(16f, 14f)
                horizontalLineToRelative(1.49f)
                verticalLineTo(4.25f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-9f)
                curveTo(5.01f, 2f, 4f, 3f, 4f, 4.25f)
                close()
                moveTo(5.25f, 8f)
                curveTo(4.01f, 8f, 3f, 9f, 3f, 10.25f)
                verticalLineToRelative(8.5f)
                curveTo(3f, 20.55f, 4.46f, 22f, 6.25f, 22f)
                horizontalLineToRelative(11.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(15.9f)
                curveToRelative(-0.2f, 0f, -0.4f, -0.09f, -0.55f, -0.24f)
                lineToRelative(-5.6f, -6.04f)
                arcTo(2.25f, 2.25f, 0f, false, false, 8.1f, 8f)
                horizontalLineTo(5.25f)
                close()
            }
        }.build()
        return _DocumentFolder24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentFolder24: ImageVector? = null
