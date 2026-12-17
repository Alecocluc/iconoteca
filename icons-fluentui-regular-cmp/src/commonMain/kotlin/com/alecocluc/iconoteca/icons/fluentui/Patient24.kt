package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Patient24: ImageVector
    get() {
        if (_Patient24 != null) {
            return _Patient24!!
        }
        _Patient24 = ImageVector.Builder(
            name = "Patient24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.75f, 2f)
                curveTo(18.99f, 2f, 20f, 3f, 20f, 4.25f)
                verticalLineToRelative(15.5f)
                curveTo(20f, 21f, 19f, 22f, 17.75f, 22f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 22f, 4f, 21f, 4f, 19.75f)
                verticalLineTo(4.25f)
                curveToRelative(0f, -1.2f, 0.93f, -2.17f, 2.1f, -2.24f)
                lineTo(6.25f, 2f)
                horizontalLineToRelative(11.5f)
                close()
                moveToRelative(0.75f, 14f)
                horizontalLineToRelative(-13f)
                verticalLineToRelative(3.75f)
                curveToRelative(0f, 0.42f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.33f, 0.75f, -0.75f)
                verticalLineTo(16f)
                close()
                moveTo(7.75f, 17.5f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineToRelative(-8.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(8.6f)
                horizontalLineToRelative(-8.5f)
                close()
                moveToRelative(10f, -14f)
                horizontalLineTo(6.15f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.65f, 0.75f)
                verticalLineTo(14.5f)
                horizontalLineTo(8f)
                verticalLineToRelative(-2.25f)
                curveToRelative(0f, -0.65f, 0.5f, -1.18f, 1.12f, -1.25f)
                horizontalLineToRelative(5.63f)
                curveToRelative(0.65f, 0f, 1.18f, 0.49f, 1.24f, 1.12f)
                lineToRelative(0.01f, 0.13f)
                verticalLineToRelative(2.25f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
                moveToRelative(-3.25f, 9f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-2f)
                close()
                moveTo(12f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
            }
        }.build()
        return _Patient24!!
    }

@Suppress("ObjectPropertyName")
private var _Patient24: ImageVector? = null
