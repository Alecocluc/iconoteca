package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LaptopSettings32: ImageVector
    get() {
        if (_LaptopSettings32 != null) {
            return _LaptopSettings32!!
        }
        _LaptopSettings32 = ImageVector.Builder(
            name = "LaptopSettings32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 9.25f)
                curveTo(4f, 7.45f, 5.46f, 6f, 7.25f, 6f)
                horizontalLineToRelative(17.5f)
                curveTo(26.55f, 6f, 28f, 7.46f, 28f, 9.25f)
                verticalLineToRelative(4.95f)
                arcTo(9f, 9f, 0f, false, false, 14.5f, 22f)
                horizontalLineTo(7.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 4f, 18.75f)
                verticalLineToRelative(-9.5f)
                close()
                moveTo(15.44f, 26f)
                arcToRelative(8.94f, 8.94f, 0f, false, true, -0.72f, -2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(12.44f)
                close()
                moveToRelative(3.4f, -7.96f)
                curveToRelative(0.26f, 0.84f, -0.25f, 1.73f, -1.11f, 1.92f)
                lineToRelative(-1.54f, 0.35f)
                arcToRelative(7.52f, 7.52f, 0f, false, false, -0.04f, 3.2f)
                lineToRelative(1.7f, 0.42f)
                curveToRelative(0.83f, 0.2f, 1.33f, 1.06f, 1.1f, 1.89f)
                lineToRelative(-0.5f, 1.72f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 2.75f, 1.6f)
                lineToRelative(1.26f, -1.3f)
                curveToRelative(0.6f, -0.62f, 1.6f, -0.62f, 2.2f, 0f)
                lineToRelative(1.23f, 1.27f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 2.73f, -1.63f)
                lineToRelative(-0.46f, -1.52f)
                arcToRelative(1.52f, 1.52f, 0f, false, true, 1.11f, -1.92f)
                lineToRelative(1.54f, -0.35f)
                arcToRelative(7.52f, 7.52f, 0f, false, false, 0.04f, -3.2f)
                lineToRelative(-1.7f, -0.42f)
                arcToRelative(1.52f, 1.52f, 0f, false, true, -1.1f, -1.89f)
                lineToRelative(0.5f, -1.72f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -2.75f, -1.6f)
                lineToRelative(-1.26f, 1.3f)
                curveToRelative(-0.6f, 0.62f, -1.6f, 0.62f, -2.2f, 0f)
                lineToRelative(-1.23f, -1.27f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -2.73f, 1.63f)
                lineToRelative(0.46f, 1.52f)
                close()
                moveTo(25.5f, 22f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
            }
        }.build()
        return _LaptopSettings32!!
    }

@Suppress("ObjectPropertyName")
private var _LaptopSettings32: ImageVector? = null
