package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Backpack48: ImageVector
    get() {
        if (_Backpack48 != null) {
            return _Backpack48!!
        }
        _Backpack48 = ImageVector.Builder(
            name = "Backpack48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.18f, 18.5f)
                arcToRelative(2.68f, 2.68f, 0f, false, false, -2.68f, 2.68f)
                curveToRelative(0f, 0.18f, 0.14f, 0.32f, 0.32f, 0.32f)
                horizontalLineToRelative(10.36f)
                curveToRelative(0.18f, 0f, 0.32f, -0.14f, 0.32f, -0.32f)
                curveToRelative(0f, -1.48f, -1.2f, -2.68f, -2.68f, -2.68f)
                horizontalLineToRelative(-5.64f)
                close()
                moveTo(24f, 4f)
                arcToRelative(8f, 8f, 0f, false, false, -7.95f, 7.11f)
                arcTo(16f, 16f, 0f, false, false, 8f, 25f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(-3f)
                arcToRelative(16f, 16f, 0f, false, false, -8.05f, -13.89f)
                arcTo(8f, 8f, 0f, false, false, 24f, 4f)
                close()
                moveToRelative(0f, 5f)
                curveToRelative(-1.76f, 0f, -3.46f, 0.29f, -5.05f, 0.81f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 10.1f, 0f)
                arcTo(15.98f, 15.98f, 0f, false, false, 24f, 9f)
                close()
                moveToRelative(-8f, 12.18f)
                arcTo(5.18f, 5.18f, 0f, false, true, 21.18f, 16f)
                horizontalLineToRelative(5.64f)
                arcTo(5.18f, 5.18f, 0f, false, true, 32f, 21.18f)
                arcTo(2.82f, 2.82f, 0f, false, true, 29.18f, 24f)
                horizontalLineTo(18.82f)
                arcTo(2.82f, 2.82f, 0f, false, true, 16f, 21.18f)
                close()
                moveToRelative(0f, 9.32f)
                verticalLineToRelative(3.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineTo(30.5f)
                horizontalLineTo(40f)
                verticalLineToRelative(8.25f)
                curveToRelative(0f, 2.9f, -2.35f, 5.25f, -5.25f, 5.25f)
                horizontalLineToRelative(-21.5f)
                arcTo(5.25f, 5.25f, 0f, false, true, 8f, 38.75f)
                verticalLineTo(30.5f)
                horizontalLineToRelative(8f)
                close()
            }
        }.build()
        return _Backpack48!!
    }

@Suppress("ObjectPropertyName")
private var _Backpack48: ImageVector? = null
