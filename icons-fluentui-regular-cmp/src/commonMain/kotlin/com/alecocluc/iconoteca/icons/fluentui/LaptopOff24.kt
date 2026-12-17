package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LaptopOff24: ImageVector
    get() {
        if (_LaptopOff24 != null) {
            return _LaptopOff24!!
        }
        _LaptopOff24 = ImageVector.Builder(
            name = "LaptopOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.22f, 2.22f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(18.5f, 18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineTo(17.94f, 19f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(13.69f)
                lineToRelative(-1.5f, -1.5f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 16f, 4f, 15f, 4f, 13.75f)
                verticalLineToRelative(-7.5f)
                curveToRelative(0f, -0.35f, 0.08f, -0.68f, 0.22f, -0.97f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveTo(17.75f, 4f)
                curveTo(18.99f, 4f, 20f, 5f, 20f, 6.25f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.83f, -0.45f, 1.56f, -1.12f, 1.95f)
                lineToRelative(-1.2f, -1.2f)
                horizontalLineToRelative(0.07f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(8.68f)
                lineTo(7.18f, 4f)
                horizontalLineToRelative(10.57f)
                close()
                moveTo(5.5f, 13.75f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(7.19f)
                lineTo(5.5f, 6.56f)
                verticalLineToRelative(7.19f)
                close()
            }
        }.build()
        return _LaptopOff24!!
    }

@Suppress("ObjectPropertyName")
private var _LaptopOff24: ImageVector? = null
