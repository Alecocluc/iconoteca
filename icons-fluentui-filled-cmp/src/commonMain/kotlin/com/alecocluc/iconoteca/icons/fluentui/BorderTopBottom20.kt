package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BorderTopBottom20: ImageVector
    get() {
        if (_BorderTopBottom20 != null) {
            return _BorderTopBottom20!!
        }
        _BorderTopBottom20 = ImageVector.Builder(
            name = "BorderTopBottom20",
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
                moveToRelative(-3f, 6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(2.5f)
                close()
                moveToRelative(12.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(2.5f)
                close()
                moveToRelative(-10.9f, 3.3f)
                curveToRelative(0.22f, 0.56f, 0.77f, 0.95f, 1.4f, 0.95f)
                horizontalLineToRelative(8f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.43f, -1.03f)
                verticalLineToRelative(-0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.38f, 0.58f)
                arcTo(3f, 3f, 0f, false, true, 14f, 17f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -2.81f, -1.96f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.41f, -0.49f)
                close()
            }
        }.build()
        return _BorderTopBottom20!!
    }

@Suppress("ObjectPropertyName")
private var _BorderTopBottom20: ImageVector? = null
