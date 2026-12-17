package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PhoneChat16: ImageVector
    get() {
        if (_PhoneChat16 != null) {
            return _PhoneChat16!!
        }
        _PhoneChat16 = ImageVector.Builder(
            name = "PhoneChat16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.75f, 1f)
                curveTo(4.78f, 1f, 4f, 1.78f, 4f, 2.75f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(0.37f)
                lineToRelative(0.3f, -1f)
                horizontalLineToRelative(-0.67f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(3.27f)
                arcToRelative(5.57f, 5.57f, 0f, false, true, 1f, 0f)
                verticalLineTo(2.75f)
                curveTo(12f, 1.78f, 11.22f, 1f, 10.25f, 1f)
                horizontalLineToRelative(-4.5f)
                close()
                moveToRelative(5.75f, 15f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -3.94f, -2.32f)
                lineToRelative(-0.54f, 1.8f)
                curveToRelative(-0.1f, 0.3f, 0.2f, 0.6f, 0.5f, 0.5f)
                lineToRelative(1.8f, -0.54f)
                curveToRelative(0.64f, 0.36f, 1.39f, 0.56f, 2.18f, 0.56f)
                close()
                moveTo(9f, 10.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(0.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                close()
            }
        }.build()
        return _PhoneChat16!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneChat16: ImageVector? = null
