package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShiftsDay20: ImageVector
    get() {
        if (_ShiftsDay20 != null) {
            return _ShiftsDay20!!
        }
        _ShiftsDay20 = ImageVector.Builder(
            name = "ShiftsDay20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineToRelative(-9f)
                close()
                moveToRelative(3.4f, 2.04f)
                arcToRelative(1.82f, 1.82f, 0f, false, false, -0.34f, 0.5f)
                lineToRelative(-0.03f, 0.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.94f, 0.34f)
                lineToRelative(0.02f, -0.05f)
                lineToRelative(0.13f, -0.17f)
                curveToRelative(0.12f, -0.11f, 0.3f, -0.24f, 0.65f, -0.24f)
                curveToRelative(0.4f, 0f, 0.64f, 0.23f, 0.75f, 0.54f)
                curveToRelative(0.1f, 0.33f, 0.03f, 0.72f, -0.24f, 0.96f)
                curveToRelative(-0.15f, 0.15f, -0.34f, 0.28f, -0.58f, 0.44f)
                lineToRelative(-0.04f, 0.02f)
                curveToRelative(-0.22f, 0.15f, -0.47f, 0.31f, -0.7f, 0.51f)
                arcTo(2.52f, 2.52f, 0f, false, false, 6f, 12.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, 0.5f)
                horizontalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(7.07f)
                curveToRelative(0.1f, -0.32f, 0.29f, -0.56f, 0.54f, -0.77f)
                curveToRelative(0.18f, -0.15f, 0.39f, -0.3f, 0.62f, -0.44f)
                lineToRelative(0.02f, -0.02f)
                curveToRelative(0.23f, -0.15f, 0.5f, -0.33f, 0.72f, -0.54f)
                curveToRelative(0.58f, -0.54f, 0.71f, -1.34f, 0.5f, -2f)
                arcTo(1.74f, 1.74f, 0f, false, false, 7.77f, 7f)
                curveToRelative(-0.64f, 0f, -1.09f, 0.26f, -1.36f, 0.54f)
                close()
                moveTo(11.5f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, 0.5f)
                horizontalLineTo(13f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _ShiftsDay20!!
    }

@Suppress("ObjectPropertyName")
private var _ShiftsDay20: ImageVector? = null
