package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonTag28: ImageVector
    get() {
        if (_PersonTag28 != null) {
            return _PersonTag28!!
        }
        _PersonTag28 = ImageVector.Builder(
            name = "PersonTag28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.22f, 25.14f)
                curveToRelative(-1.5f, 0.55f, -3.27f, 0.85f, -5.22f, 0.85f)
                curveToRelative(-5.79f, 0f, -10f, -2.56f, -10f, -6.28f)
                verticalLineTo(19f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(3.68f)
                arcToRelative(3f, 3f, 0f, false, false, 0.88f, 2.12f)
                lineToRelative(3.34f, 3.34f)
                close()
                moveToRelative(-2.13f, -12f)
                arcToRelative(3f, 3f, 0f, false, false, -0.83f, 0.42f)
                arcTo(5.99f, 5.99f, 0f, false, true, 6f, 8f)
                arcToRelative(6f, 6f, 0f, true, true, 9.09f, 5.14f)
                close()
                moveTo(14f, 16f)
                verticalLineToRelative(3.68f)
                arcToRelative(2f, 2f, 0f, false, false, 0.59f, 1.41f)
                lineToRelative(5.32f, 5.32f)
                arcToRelative(2f, 2f, 0f, false, false, 2.83f, 0f)
                lineToRelative(3.68f, -3.67f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -2.83f)
                lineToRelative(-5.33f, -5.32f)
                arcToRelative(2f, 2f, 0f, false, false, -1.41f, -0.59f)
                horizontalLineTo(16f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                close()
                moveToRelative(3f, 2f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
            }
        }.build()
        return _PersonTag28!!
    }

@Suppress("ObjectPropertyName")
private var _PersonTag28: ImageVector? = null
