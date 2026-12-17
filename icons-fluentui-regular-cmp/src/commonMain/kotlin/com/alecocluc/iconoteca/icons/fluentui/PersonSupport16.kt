package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonSupport16: ImageVector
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
                moveTo(8f, 12f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.47f, -1.22f)
                arcTo(4.98f, 4.98f, 0f, false, true, 3f, 6f)
                arcToRelative(5f, 5f, 0f, false, true, 9.98f, -0.5f)
                curveToRelative(0.02f, 0.28f, -0.2f, 0.5f, -0.48f, 0.5f)
                curveToRelative(-0.28f, 0f, -0.5f, -0.22f, -0.53f, -0.5f)
                arcToRelative(4f, 4f, 0f, true, false, -5.29f, 4.28f)
                arcTo(1.5f, 1.5f, 0f, true, true, 8f, 12f)
                close()
                moveToRelative(-4f, -1.5f)
                verticalLineToRelative(-0.03f)
                arcToRelative(6.03f, 6.03f, 0f, false, true, -0.75f, -0.8f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.25f, 0.83f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.97f, 1.86f, 4f, 5f, 4f)
                curveToRelative(3.14f, 0f, 5f, -2.03f, 5f, -4f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(10f)
                curveToRelative(0.22f, 0.3f, 0.38f, 0.63f, 0.45f, 1f)
                horizontalLineToRelative(1.05f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.44f, -1.43f, 3f, -4f, 3f)
                curveToRelative(-2.57f, 0f, -4f, -1.56f, -4f, -3f)
                verticalLineToRelative(-0.5f)
                close()
                moveTo(8f, 8f)
                curveToRelative(-0.6f, 0f, -1.14f, 0.2f, -1.57f, 0.56f)
                arcTo(3.01f, 3.01f, 0f, false, true, 5f, 6f)
                arcToRelative(3f, 3f, 0f, true, true, 4.57f, 2.56f)
                arcTo(2.49f, 2.49f, 0f, false, false, 8f, 8f)
                close()
                moveTo(6f, 6f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -4f, 0f)
                close()
            }
        }.build()
        return _PersonSupport16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSupport16: ImageVector? = null
