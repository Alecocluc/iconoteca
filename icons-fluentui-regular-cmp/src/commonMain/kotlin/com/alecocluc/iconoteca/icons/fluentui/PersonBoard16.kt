package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonBoard16: ImageVector
    get() {
        if (_PersonBoard16 != null) {
            return _PersonBoard16!!
        }
        _PersonBoard16 = ImageVector.Builder(
            name = "PersonBoard16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 6.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveTo(4f, 8.25f)
                curveTo(4f, 7.56f, 4.56f, 7f, 5.25f, 7f)
                horizontalLineToRelative(3.5f)
                curveTo(9.44f, 7f, 10f, 7.56f, 10f, 8.25f)
                verticalLineToRelative(0.25f)
                curveToRelative(0f, 0.44f, -0.19f, 0.96f, -0.69f, 1.36f)
                curveToRelative(-0.49f, 0.4f, -1.24f, 0.64f, -2.31f, 0.64f)
                curveToRelative(-1.08f, 0f, -1.83f, -0.25f, -2.32f, -0.65f)
                curveToRelative(-0.5f, -0.4f, -0.68f, -0.92f, -0.68f, -1.35f)
                verticalLineToRelative(-0.25f)
                close()
                moveTo(5.25f, 8f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                verticalLineToRelative(0.25f)
                curveToRelative(0f, 0.14f, 0.06f, 0.37f, 0.31f, 0.58f)
                curveToRelative(0.26f, 0.2f, 0.76f, 0.42f, 1.69f, 0.42f)
                curveToRelative(0.93f, 0f, 1.43f, -0.21f, 1.69f, -0.42f)
                curveToRelative(0.25f, -0.2f, 0.31f, -0.43f, 0.31f, -0.58f)
                verticalLineToRelative(-0.25f)
                arcTo(0.25f, 0.25f, 0f, false, false, 8.75f, 8f)
                horizontalLineToRelative(-3.5f)
                close()
                moveTo(4.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 12f)
                horizontalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12f, 9.5f)
                verticalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 9.5f, 2f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(5f, 1f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 9.5f)
                verticalLineToRelative(-5f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(-5f, 10f)
                curveToRelative(0.46f, 0.6f, 1.18f, 1f, 2f, 1f)
                horizontalLineToRelative(3f)
                arcTo(4.5f, 4.5f, 0f, false, false, 14f, 9.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.82f, -0.4f, -1.54f, -1f, -2f)
                verticalLineToRelative(5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 9.5f, 13f)
                horizontalLineToRelative(-5f)
                close()
            }
        }.build()
        return _PersonBoard16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonBoard16: ImageVector? = null
