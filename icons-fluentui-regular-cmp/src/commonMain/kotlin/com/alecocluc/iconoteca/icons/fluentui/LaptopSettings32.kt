package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LaptopSettings32: ImageVector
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
                moveTo(7.25f, 6f)
                arcTo(3.25f, 3.25f, 0f, false, false, 4f, 9.25f)
                verticalLineToRelative(9.5f)
                curveTo(4f, 20.55f, 5.46f, 22f, 7.25f, 22f)
                horizontalLineToRelative(7.25f)
                curveToRelative(0f, -0.69f, 0.08f, -1.36f, 0.22f, -2f)
                horizontalLineTo(7.25f)
                curveTo(6.56f, 20f, 6f, 19.44f, 6f, 18.75f)
                verticalLineToRelative(-9.5f)
                curveTo(6f, 8.56f, 6.56f, 8f, 7.25f, 8f)
                horizontalLineToRelative(17.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(4.1f)
                curveToRelative(0.7f, 0.2f, 1.38f, 0.5f, 2f, 0.85f)
                verticalLineTo(9.25f)
                curveTo(28f, 7.45f, 26.54f, 6f, 24.75f, 6f)
                horizontalLineTo(7.25f)
                close()
                moveTo(3f, 24f)
                horizontalLineToRelative(11.72f)
                curveToRelative(0.16f, 0.7f, 0.4f, 1.37f, 0.72f, 2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                close()
                moveToRelative(15.84f, -5.96f)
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
