package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Backpack48: ImageVector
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
                moveTo(16f, 21.18f)
                arcTo(2.82f, 2.82f, 0f, false, false, 18.82f, 24f)
                horizontalLineToRelative(10.36f)
                arcTo(2.82f, 2.82f, 0f, false, false, 32f, 21.18f)
                arcTo(5.18f, 5.18f, 0f, false, false, 26.82f, 16f)
                horizontalLineToRelative(-5.64f)
                arcTo(5.18f, 5.18f, 0f, false, false, 16f, 21.18f)
                close()
                moveToRelative(5.18f, -2.68f)
                horizontalLineToRelative(5.64f)
                curveToRelative(1.48f, 0f, 2.68f, 1.2f, 2.68f, 2.68f)
                curveToRelative(0f, 0.18f, -0.14f, 0.32f, -0.32f, 0.32f)
                horizontalLineTo(18.82f)
                arcToRelative(0.32f, 0.32f, 0f, false, true, -0.32f, -0.32f)
                curveToRelative(0f, -1.48f, 1.2f, -2.68f, 2.68f, -2.68f)
                close()
                moveTo(24f, 4f)
                arcToRelative(8f, 8f, 0f, false, false, -7.95f, 7.11f)
                arcTo(16f, 16f, 0f, false, false, 8f, 25f)
                verticalLineToRelative(13.75f)
                curveToRelative(0f, 2.9f, 2.35f, 5.25f, 5.25f, 5.25f)
                horizontalLineToRelative(21.5f)
                curveToRelative(2.9f, 0f, 5.25f, -2.35f, 5.25f, -5.25f)
                verticalLineTo(25f)
                arcToRelative(16f, 16f, 0f, false, false, -8.05f, -13.89f)
                arcTo(8f, 8f, 0f, false, false, 24f, 4f)
                close()
                moveToRelative(13.5f, 24f)
                horizontalLineToRelative(-27f)
                verticalLineToRelative(-3f)
                arcToRelative(13.5f, 13.5f, 0f, false, true, 27f, 0f)
                verticalLineToRelative(3f)
                close()
                moveTo(16f, 30.5f)
                verticalLineToRelative(3.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineTo(30.5f)
                horizontalLineToRelative(19f)
                verticalLineToRelative(8.25f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.75f, 2.75f)
                horizontalLineToRelative(-21.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.75f, -2.75f)
                verticalLineTo(30.5f)
                horizontalLineTo(16f)
                close()
                moveTo(24f, 9f)
                curveToRelative(-1.76f, 0f, -3.46f, 0.29f, -5.05f, 0.81f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 10.1f, 0f)
                arcTo(15.98f, 15.98f, 0f, false, false, 24f, 9f)
                close()
            }
        }.build()
        return _Backpack48!!
    }

@Suppress("ObjectPropertyName")
private var _Backpack48: ImageVector? = null
