package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonHome20: ImageVector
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
                moveToRelative(-4.17f, 2.37f)
                arcToRelative(2f, 2f, 0f, false, false, -0.67f, 1.5f)
                verticalLineToRelative(3.84f)
                arcToRelative(8.46f, 8.46f, 0f, false, true, -3.87f, -1.16f)
                arcTo(4.35f, 4.35f, 0f, false, true, 3f, 13f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(6.49f)
                lineToRelative(-1.82f, 1.62f)
                close()
                moveTo(10f, 2f)
                arcToRelative(4f, 4f, 0f, true, true, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                close()
            }
        }.build()
        return _PersonHome20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonHome20: ImageVector? = null
