package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonSupport28: ImageVector
    get() {
        if (_PersonSupport28 != null) {
            return _PersonSupport28!!
        }
        _PersonSupport28 = ImageVector.Builder(
            name = "PersonSupport28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.17f, 17.8f)
                verticalLineToRelative(-0.01f)
                arcTo(7.99f, 7.99f, 0f, false, true, 6f, 10f)
                arcToRelative(8f, 8f, 0f, false, true, 15.96f, -0.75f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, -0.72f, 0.75f)
                curveToRelative(-0.41f, 0f, -0.75f, -0.34f, -0.8f, -0.75f)
                arcTo(6.5f, 6.5f, 0f, true, false, 11.5f, 16f)
                lineToRelative(0.04f, 0.02f)
                curveToRelative(0.2f, 0.08f, 0.4f, 0.15f, 0.61f, 0.21f)
                curveToRelative(0.04f, -0.08f, 0.07f, -0.16f, 0.12f, -0.23f)
                arcToRelative(2f, 2f, 0f, true, true, -0.1f, 1.8f)
                close()
                moveToRelative(-0.99f, 1.27f)
                arcToRelative(9.51f, 9.51f, 0f, false, true, -4.53f, -3.05f)
                arcTo(3f, 3f, 0f, false, false, 4f, 19f)
                verticalLineToRelative(0.71f)
                curveTo(4f, 23.43f, 8.21f, 26f, 14f, 26f)
                reflectiveCurveToRelative(10f, -2.7f, 10f, -6.29f)
                verticalLineTo(19f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineToRelative(-3.64f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -6.18f, 3.07f)
                close()
                moveTo(19f, 10f)
                arcToRelative(4.99f, 4.99f, 0f, true, false, -10f, 0f)
                arcToRelative(4.98f, 4.98f, 0f, false, false, 2.64f, 4.41f)
                arcToRelative(3.49f, 3.49f, 0f, false, true, 4.72f, 0f)
                arcTo(5f, 5f, 0f, false, false, 19f, 10f)
                close()
            }
        }.build()
        return _PersonSupport28!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSupport28: ImageVector? = null
