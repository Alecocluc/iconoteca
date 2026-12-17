package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonBoard16: ImageVector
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
                moveTo(7f, 6.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
                moveToRelative(-1.75f, 0.63f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.62f, 0f, 1.13f, 0.5f, 1.13f, 1.12f)
                verticalLineToRelative(0.25f)
                curveToRelative(0f, 0.4f, -0.18f, 0.89f, -0.65f, 1.26f)
                curveToRelative(-0.46f, 0.38f, -1.18f, 0.62f, -2.23f, 0.62f)
                curveToRelative(-1.06f, 0f, -1.78f, -0.25f, -2.24f, -0.62f)
                arcToRelative(1.63f, 1.63f, 0f, false, true, -0.63f, -1.26f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -0.62f, 0.5f, -1.13f, 1.12f, -1.13f)
                close()
                moveTo(4.5f, 13f)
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
