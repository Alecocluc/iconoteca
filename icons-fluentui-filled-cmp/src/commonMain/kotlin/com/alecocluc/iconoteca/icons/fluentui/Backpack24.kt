package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Backpack24: ImageVector
    get() {
        if (_Backpack24 != null) {
            return _Backpack24!!
        }
        _Backpack24 = ImageVector.Builder(
            name = "Backpack24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.74f, 3.42f)
                arcTo(8f, 8f, 0f, false, false, 4f, 12.5f)
                verticalLineTo(14f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-1.5f)
                arcToRelative(8f, 8f, 0f, false, false, -4.26f, -7.08f)
                arcTo(3.75f, 3.75f, 0f, false, false, 12f, 2f)
                close()
                moveToRelative(8f, 13.71f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(1.54f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-1.54f)
                horizontalLineTo(4f)
                verticalLineToRelative(3.04f)
                curveTo(4f, 20.55f, 5.46f, 22f, 7.25f, 22f)
                horizontalLineToRelative(9.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-3.04f)
                close()
                moveTo(12f, 4.5f)
                curveToRelative(-0.7f, 0f, -1.37f, 0.09f, -2.02f, 0.26f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 4.04f, 0f)
                arcTo(8.01f, 8.01f, 0f, false, false, 12f, 4.5f)
                close()
                moveToRelative(-4f, 5.92f)
                arcTo(2.42f, 2.42f, 0f, false, true, 10.42f, 8f)
                horizontalLineToRelative(3.16f)
                arcTo(2.42f, 2.42f, 0f, false, true, 16f, 10.42f)
                curveToRelative(0f, 0.87f, -0.7f, 1.58f, -1.58f, 1.58f)
                horizontalLineTo(9.58f)
                curveTo(8.71f, 12f, 8f, 11.3f, 8f, 10.42f)
                close()
                moveToRelative(2.42f, -0.92f)
                curveToRelative(-0.51f, 0f, -0.92f, 0.41f, -0.92f, 0.92f)
                curveToRelative(0f, 0.04f, 0.04f, 0.08f, 0.08f, 0.08f)
                horizontalLineToRelative(4.84f)
                curveToRelative(0.04f, 0f, 0.08f, -0.04f, 0.08f, -0.08f)
                curveToRelative(0f, -0.51f, -0.41f, -0.92f, -0.92f, -0.92f)
                horizontalLineToRelative(-3.16f)
                close()
            }
        }.build()
        return _Backpack24!!
    }

@Suppress("ObjectPropertyName")
private var _Backpack24: ImageVector? = null
