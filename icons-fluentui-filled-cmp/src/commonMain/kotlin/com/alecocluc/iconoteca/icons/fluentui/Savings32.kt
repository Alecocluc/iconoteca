package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Savings32: ImageVector
    get() {
        if (_Savings32 != null) {
            return _Savings32!!
        }
        _Savings32 = ImageVector.Builder(
            name = "Savings32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 3.5f)
                curveToRelative(0f, -1.45f, 1.8f, -2f, 2.68f, -0.96f)
                arcToRelative(12.89f, 12.89f, 0f, false, false, 2.83f, 2.72f)
                curveToRelative(0.43f, 0.27f, 0.83f, 0.45f, 1.26f, 0.56f)
                arcToRelative(7.46f, 7.46f, 0f, false, false, -1.27f, 4.35f)
                arcToRelative(4.12f, 4.12f, 0f, false, false, 2.66f, 3.68f)
                lineToRelative(5.65f, 2.28f)
                curveToRelative(1.24f, 0.5f, 3.1f, 0.56f, 4.47f, -0.8f)
                arcToRelative(7.51f, 7.51f, 0f, false, false, 1.74f, -2.67f)
                arcTo(10.02f, 10.02f, 0f, false, true, 27f, 24.16f)
                verticalLineToRelative(2.84f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineToRelative(-2f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                horizontalLineToRelative(-4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-2f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineToRelative(-0.86f)
                arcToRelative(9.52f, 9.52f, 0f, false, true, -4.3f, -5.02f)
                curveToRelative(-0.08f, -0.2f, -0.22f, -0.29f, -0.32f, -0.3f)
                arcTo(3f, 3f, 0f, false, true, 2f, 17.87f)
                verticalLineToRelative(-1.76f)
                arcToRelative(3f, 3f, 0f, false, true, 2.38f, -2.93f)
                curveToRelative(0.1f, -0.02f, 0.24f, -0.12f, 0.31f, -0.31f)
                arcTo(9.52f, 9.52f, 0f, false, true, 9f, 7.86f)
                verticalLineTo(3.5f)
                close()
                moveTo(10.5f, 15f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveToRelative(5.5f, -5f)
                arcToRelative(6f, 6f, 0f, true, true, 10.22f, 4.26f)
                curveToRelative(-0.82f, 0.82f, -1.99f, 0.83f, -2.85f, 0.48f)
                lineToRelative(-5.65f, -2.28f)
                arcTo(2.62f, 2.62f, 0f, false, true, 16f, 10f)
                close()
            }
        }.build()
        return _Savings32!!
    }

@Suppress("ObjectPropertyName")
private var _Savings32: ImageVector? = null
