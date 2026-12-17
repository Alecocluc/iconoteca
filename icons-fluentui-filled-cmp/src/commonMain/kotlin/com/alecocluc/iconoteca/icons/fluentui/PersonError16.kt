package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonError16: ImageVector
    get() {
        if (_PersonError16 != null) {
            return _PersonError16!!
        }
        _PersonError16 = ImageVector.Builder(
            name = "PersonError16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 6f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveTo(5.6f, 8f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, 0.62f, 5.96f)
                curveTo(3.55f, 13.66f, 2f, 11.8f, 2f, 10f)
                verticalLineToRelative(-0.5f)
                curveTo(2f, 8.67f, 2.67f, 8f, 3.5f, 8f)
                horizontalLineToRelative(2.1f)
                close()
                moveToRelative(4.9f, 3.88f)
                arcToRelative(0.62f, 0.62f, 0f, true, false, 0f, 1.24f)
                arcToRelative(0.62f, 0.62f, 0f, false, false, 0f, -1.24f)
                close()
                moveToRelative(0f, -3.88f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveTo(7f, 1.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.63f, 3.57f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -3.3f, 1.85f)
                arcTo(2.75f, 2.75f, 0f, false, true, 7f, 1.5f)
                close()
            }
        }.build()
        return _PersonError16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonError16: ImageVector? = null
