package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonShield32: ImageVector
    get() {
        if (_PersonShield32 != null) {
            return _PersonShield32!!
        }
        _PersonShield32 = ImageVector.Builder(
            name = "PersonShield32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.3f, 15.77f)
                arcToRelative(1.08f, 1.08f, 0f, false, true, 1.4f, 0f)
                curveToRelative(0.95f, 0.88f, 2.76f, 2.3f, 4.99f, 2.58f)
                curveToRelative(0.44f, 0.06f, 0.81f, 0.4f, 0.81f, 0.8f)
                verticalLineToRelative(3.88f)
                curveToRelative(0f, 5.2f, -5.17f, 7.09f, -6.29f, 7.44f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, -0.42f, 0f)
                curveToRelative(-1.12f, -0.35f, -6.29f, -2.24f, -6.29f, -7.44f)
                verticalLineToRelative(-3.87f)
                curveToRelative(0f, -0.42f, 0.37f, -0.75f, 0.81f, -0.8f)
                curveToRelative(2.23f, -0.3f, 4.04f, -1.7f, 4.98f, -2.6f)
                close()
                moveTo(16.31f, 18f)
                curveToRelative(-0.16f, 0.26f, -0.27f, 0.56f, -0.3f, 0.9f)
                lineToRelative(-0.02f, 0.26f)
                verticalLineTo(20f)
                horizontalLineTo(7.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.47f, 0.94f, 2.95f, 2.76f, 4.1f)
                curveToRelative(1.8f, 1.16f, 4.36f, 1.9f, 7.24f, 1.9f)
                curveToRelative(0.53f, 0f, 1.05f, -0.03f, 1.56f, -0.08f)
                curveToRelative(0.5f, 0.7f, 1.1f, 1.3f, 1.69f, 1.79f)
                curveToRelative(-1.04f, 0.19f, -2.13f, 0.29f, -3.25f, 0.29f)
                curveToRelative(-3.2f, 0f, -6.14f, -0.82f, -8.32f, -2.2f)
                curveTo(5.52f, 26.41f, 4f, 24.4f, 4f, 22f)
                verticalLineToRelative(-0.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 7.5f, 18f)
                horizontalLineToRelative(8.82f)
                close()
                moveTo(16f, 2f)
                arcToRelative(7f, 7f, 0f, true, true, 0f, 14f)
                arcToRelative(7f, 7f, 0f, false, true, 0f, -14f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(5f, 5f, 0f, true, false, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, -10f)
                close()
            }
        }.build()
        return _PersonShield32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonShield32: ImageVector? = null
