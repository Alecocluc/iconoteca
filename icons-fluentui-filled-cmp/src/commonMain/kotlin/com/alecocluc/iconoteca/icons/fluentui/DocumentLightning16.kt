package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentLightning16: ImageVector
    get() {
        if (_DocumentLightning16 != null) {
            return _DocumentLightning16!!
        }
        _DocumentLightning16 = ImageVector.Builder(
            name = "DocumentLightning16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 1f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-7f)
                curveToRelative(-0.2f, 0f, -0.4f, -0.04f, -0.58f, -0.12f)
                lineToRelative(4.12f, -3.85f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -0.9f, -3f)
                lineToRelative(0.34f, -1.06f)
                arcTo(1.5f, 1.5f, 0f, false, false, 7.06f, 5f)
                horizontalLineTo(4f)
                verticalLineTo(2.5f)
                curveTo(4f, 1.67f, 4.67f, 1f, 5.5f, 1f)
                horizontalLineTo(9f)
                close()
                moveToRelative(1f, 0.25f)
                verticalLineTo(4.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3.25f)
                lineTo(10f, 1.25f)
                close()
                moveTo(1.5f, 12f)
                horizontalLineToRelative(1.75f)
                lineToRelative(-0.59f, 2.36f)
                curveToRelative(-0.12f, 0.48f, 0.46f, 0.83f, 0.83f, 0.49f)
                lineToRelative(4.87f, -4.55f)
                arcTo(0.75f, 0.75f, 0f, false, false, 7.85f, 9f)
                horizontalLineToRelative(-1.1f)
                lineToRelative(0.78f, -2.34f)
                arcTo(0.5f, 0.5f, 0f, false, false, 7.06f, 6f)
                horizontalLineTo(3.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.47f, 0.3f)
                lineToRelative(-2.08f, 5f)
                curveToRelative(-0.14f, 0.34f, 0.1f, 0.7f, 0.46f, 0.7f)
                close()
            }
        }.build()
        return _DocumentLightning16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentLightning16: ImageVector? = null
