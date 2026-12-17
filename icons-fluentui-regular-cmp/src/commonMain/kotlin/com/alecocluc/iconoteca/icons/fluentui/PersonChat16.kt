package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonChat16: ImageVector
    get() {
        if (_PersonChat16 != null) {
            return _PersonChat16!!
        }
        _PersonChat16 = ImageVector.Builder(
            name = "PersonChat16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(7.6f, 13.27f)
                lineToRelative(-0.21f, 0.7f)
                curveTo(4.62f, 13.73f, 3f, 11.84f, 3f, 10f)
                verticalLineToRelative(-0.5f)
                curveTo(3f, 8.67f, 3.67f, 8f, 4.5f, 8f)
                horizontalLineToRelative(4.54f)
                arcToRelative(4.3f, 4.3f, 0f, false, false, -1.01f, 1f)
                horizontalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.34f, 1.24f, 2.78f, 3.48f, 2.98f)
                lineToRelative(0.12f, 0.29f)
                close()
                moveTo(8f, 1.5f)
                arcTo(2.75f, 2.75f, 0f, true, true, 8f, 7f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, -5.5f)
                close()
                moveToRelative(0f, 1f)
                arcTo(1.75f, 1.75f, 0f, true, false, 8f, 6f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, -3.5f)
                close()
                moveToRelative(7f, 9f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -5.2f, 3.06f)
                lineTo(8.41f, 15f)
                arcToRelative(0.32f, 0.32f, 0f, false, true, -0.4f, -0.4f)
                lineToRelative(0.43f, -1.4f)
                arcTo(3.5f, 3.5f, 0f, true, true, 15f, 11.5f)
                close()
                moveTo(10.5f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(-0.5f, 2.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                close()
            }
        }.build()
        return _PersonChat16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonChat16: ImageVector? = null
