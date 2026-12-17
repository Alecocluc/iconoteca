package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonSupport16: ImageVector
    get() {
        if (_PersonSupport16 != null) {
            return _PersonSupport16!!
        }
        _PersonSupport16 = ImageVector.Builder(
            name = "PersonSupport16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.53f, 10.78f)
                arcToRelative(5.3f, 5.3f, 0f, false, true, -0.2f, -0.06f)
                arcToRelative(5.01f, 5.01f, 0f, true, true, 6.65f, -5.22f)
                curveToRelative(0.02f, 0.28f, -0.2f, 0.5f, -0.48f, 0.5f)
                curveToRelative(-0.28f, 0f, -0.5f, -0.22f, -0.53f, -0.5f)
                arcToRelative(4f, 4f, 0f, true, false, -5.29f, 4.28f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -0.15f, 1f)
                close()
                moveToRelative(-0.8f, 0.78f)
                arcToRelative(6.02f, 6.02f, 0f, false, true, -2.48f, -1.9f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.25f, 0.84f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.97f, 1.86f, 4f, 5f, 4f)
                curveToRelative(3.14f, 0f, 5f, -2.03f, 5f, -4f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(10f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -4.27f, 2.56f)
                close()
                moveTo(11f, 6f)
                arcToRelative(3f, 3f, 0f, true, false, -4.57f, 2.56f)
                arcToRelative(2.49f, 2.49f, 0f, false, true, 3.14f, 0f)
                arcTo(3f, 3f, 0f, false, false, 11f, 6f)
                close()
            }
        }.build()
        return _PersonSupport16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSupport16: ImageVector? = null
