package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BorderTopBottomThick20: ImageVector
    get() {
        if (_BorderTopBottomThick20 != null) {
            return _BorderTopBottomThick20!!
        }
        _BorderTopBottomThick20 = ImageVector.Builder(
            name = "BorderTopBottomThick20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 4.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.43f, 1.04f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.38f, -0.58f)
                arcTo(3f, 3f, 0f, false, true, 6f, 3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, 2.81f, 1.96f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.38f, 0.58f)
                arcTo(1.5f, 1.5f, 0f, false, false, 14f, 4.5f)
                horizontalLineTo(6f)
                close()
                moveTo(3.75f, 12f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                close()
                moveTo(14f, 15.5f)
                horizontalLineTo(6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.43f, -1.04f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.38f, 0.58f)
                arcTo(3f, 3f, 0f, false, false, 6f, 17f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 2.81f, -1.96f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.38f, -0.58f)
                lineToRelative(-0.03f, 0.08f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.4f, 0.96f)
                close()
                moveToRelative(1.5f, -4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(2.5f)
                close()
            }
        }.build()
        return _BorderTopBottomThick20!!
    }

@Suppress("ObjectPropertyName")
private var _BorderTopBottomThick20: ImageVector? = null
