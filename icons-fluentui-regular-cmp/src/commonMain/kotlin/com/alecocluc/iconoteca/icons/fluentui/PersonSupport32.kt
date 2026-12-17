package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonSupport32: ImageVector
    get() {
        if (_PersonSupport32 != null) {
            return _PersonSupport32!!
        }
        _PersonSupport32 = ImageVector.Builder(
            name = "PersonSupport32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 11f)
                arcToRelative(7f, 7f, 0f, true, true, 14f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(9f, 9f, 0f, true, false, -10.83f, 8.81f)
                arcToRelative(2f, 2f, 0f, true, false, 0.22f, -2f)
                arcTo(7f, 7f, 0f, false, true, 9f, 11f)
                close()
                moveToRelative(1f, 0f)
                arcToRelative(6f, 6f, 0f, true, true, 7.91f, 5.69f)
                arcToRelative(2.99f, 2.99f, 0f, false, false, -3.82f, 0f)
                arcTo(6f, 6f, 0f, false, true, 10f, 11f)
                close()
                moveToRelative(6f, -4f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(7.5f, 18f)
                horizontalLineToRelative(1.36f)
                curveToRelative(0.8f, 0.82f, 1.74f, 1.5f, 2.78f, 2f)
                horizontalLineTo(7.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.47f, 0.94f, 2.95f, 2.76f, 4.1f)
                curveToRelative(1.8f, 1.16f, 4.36f, 1.9f, 7.24f, 1.9f)
                reflectiveCurveToRelative(5.43f, -0.74f, 7.24f, -1.9f)
                curveTo(25.06f, 24.96f, 26f, 23.48f, 26f, 22f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-5.67f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -2f)
                horizontalLineToRelative(5.67f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, 3.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 2.4f, -1.52f, 4.42f, -3.68f, 5.8f)
                arcTo(15.67f, 15.67f, 0f, false, true, 16f, 30f)
                curveToRelative(-3.2f, 0f, -6.14f, -0.82f, -8.32f, -2.2f)
                curveTo(5.52f, 26.41f, 4f, 24.4f, 4f, 22f)
                verticalLineToRelative(-0.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 7.5f, 18f)
                close()
            }
        }.build()
        return _PersonSupport32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSupport32: ImageVector? = null
