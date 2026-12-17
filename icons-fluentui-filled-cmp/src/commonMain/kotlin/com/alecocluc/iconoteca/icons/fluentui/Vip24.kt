package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Vip24: ImageVector
    get() {
        if (_Vip24 != null) {
            return _Vip24!!
        }
        _Vip24 = ImageVector.Builder(
            name = "Vip24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.75f, 4f)
                curveTo(20.55f, 4f, 22f, 5.46f, 22f, 7.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 16.75f)
                verticalLineToRelative(-9.5f)
                curveTo(2f, 5.45f, 3.46f, 4f, 5.25f, 4f)
                horizontalLineToRelative(13.5f)
                close()
                moveToRelative(-8.74f, 4.54f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.97f, 0.45f)
                lineTo(7.5f, 13.24f)
                lineTo(5.96f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.42f, 0.52f)
                lineToRelative(1.92f, 5.26f)
                arcToRelative(1.1f, 1.1f, 0f, false, false, 2.08f, 0f)
                lineToRelative(1.92f, -5.26f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.45f, -0.97f)
                close()
                moveToRelative(2.24f, -0.04f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
                moveToRelative(3f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(13f)
                horizontalLineToRelative(1.25f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, -4.5f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(2f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(16f)
                verticalLineTo(10f)
                horizontalLineToRelative(1.25f)
                close()
            }
        }.build()
        return _Vip24!!
    }

@Suppress("ObjectPropertyName")
private var _Vip24: ImageVector? = null
