package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonHome20: ImageVector
    get() {
        if (_PersonHome20 != null) {
            return _PersonHome20!!
        }
        _PersonHome20 = ImageVector.Builder(
            name = "PersonHome20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.84f, 10.25f)
                arcToRelative(1f, 1f, 0f, false, true, 1.32f, 0f)
                lineToRelative(3.5f, 3.11f)
                arcToRelative(1f, 1f, 0f, false, true, 0.34f, 0.75f)
                verticalLineToRelative(4.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-4.4f)
                arcToRelative(1f, 1f, 0f, false, true, 0.34f, -0.75f)
                lineToRelative(3.5f, -3.1f)
                close()
                moveTo(10.36f, 12f)
                horizontalLineTo(5.01f)
                arcTo(1f, 1f, 0f, false, false, 4f, 13f)
                curveToRelative(0f, 1.3f, 0.62f, 2.28f, 1.67f, 2.95f)
                curveToRelative(0.86f, 0.55f, 2.01f, 0.9f, 3.33f, 1f)
                verticalLineToRelative(1.01f)
                arcToRelative(8.46f, 8.46f, 0f, false, true, -3.87f, -1.16f)
                arcTo(4.35f, 4.35f, 0f, false, true, 3f, 13f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(6.49f)
                lineToRelative(-1.13f, 1f)
                close()
                moveTo(10f, 2f)
                arcToRelative(4f, 4f, 0f, true, true, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
            }
        }.build()
        return _PersonHome20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonHome20: ImageVector? = null
