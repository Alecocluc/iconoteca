package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonShield28: ImageVector
    get() {
        if (_PersonShield28 != null) {
            return _PersonShield28!!
        }
        _PersonShield28 = ImageVector.Builder(
            name = "PersonShield28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.9f, 14.23f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, 1.2f, 0f)
                curveToRelative(0.8f, 0.77f, 2.33f, 2f, 4.21f, 2.24f)
                curveToRelative(0.38f, 0.05f, 0.69f, 0.34f, 0.69f, 0.7f)
                verticalLineToRelative(3.35f)
                curveToRelative(0f, 4.51f, -4.37f, 6.15f, -5.32f, 6.45f)
                arcToRelative(0.58f, 0.58f, 0f, false, true, -0.36f, 0f)
                curveToRelative(-0.95f, -0.3f, -5.32f, -1.94f, -5.32f, -6.45f)
                verticalLineToRelative(-3.35f)
                curveToRelative(0f, -0.36f, 0.31f, -0.65f, 0.69f, -0.7f)
                arcToRelative(7.94f, 7.94f, 0f, false, false, 4.21f, -2.24f)
                close()
                moveTo(14.5f, 16f)
                curveToRelative(-0.3f, 0.29f, -0.5f, 0.68f, -0.5f, 1.17f)
                verticalLineToRelative(0.33f)
                horizontalLineTo(5f)
                curveToRelative(-0.78f, 0f, -1.42f, 0.6f, -1.5f, 1.36f)
                verticalLineToRelative(0.85f)
                curveToRelative(0f, 2.68f, 3.39f, 4.79f, 8.5f, 4.79f)
                curveToRelative(1.09f, 0f, 2.1f, -0.1f, 3.02f, -0.29f)
                curveToRelative(0.3f, 0.5f, 0.65f, 0.92f, 1.02f, 1.3f)
                curveToRelative(-1.22f, 0.32f, -2.58f, 0.49f, -4.04f, 0.49f)
                curveToRelative(-5.79f, 0f, -10f, -2.57f, -10f, -6.29f)
                verticalLineTo(19f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(9.5f)
                close()
                moveTo(12f, 2f)
                arcToRelative(6f, 6f, 0f, true, true, 0f, 12f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, -9f)
                close()
            }
        }.build()
        return _PersonShield28!!
    }

@Suppress("ObjectPropertyName")
private var _PersonShield28: ImageVector? = null
