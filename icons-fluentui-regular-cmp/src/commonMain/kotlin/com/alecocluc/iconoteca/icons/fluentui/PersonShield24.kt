package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonShield24: ImageVector
    get() {
        if (_PersonShield24 != null) {
            return _PersonShield24!!
        }
        _PersonShield24 = ImageVector.Builder(
            name = "PersonShield24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.01f, 12.2f)
                arcToRelative(0.71f, 0.71f, 0f, false, true, 0.98f, 0f)
                curveToRelative(0.65f, 0.65f, 1.9f, 1.68f, 3.45f, 1.9f)
                curveToRelative(0.3f, 0.04f, 0.56f, 0.28f, 0.56f, 0.58f)
                verticalLineToRelative(2.84f)
                curveToRelative(0f, 3.82f, -3.58f, 5.2f, -4.35f, 5.46f)
                curveToRelative(-0.1f, 0.03f, -0.2f, 0.03f, -0.3f, 0f)
                curveToRelative(-0.77f, -0.26f, -4.35f, -1.64f, -4.35f, -5.46f)
                verticalLineToRelative(-2.84f)
                curveToRelative(0f, -0.3f, 0.25f, -0.54f, 0.56f, -0.59f)
                arcToRelative(6.44f, 6.44f, 0f, false, false, 3.45f, -1.9f)
                close()
                moveTo(12.16f, 14f)
                curveToRelative(-0.1f, 0.2f, -0.16f, 0.43f, -0.16f, 0.69f)
                verticalLineToRelative(0.81f)
                horizontalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(0.58f)
                curveToRelative(0f, 0.53f, 0.2f, 1.05f, 0.54f, 1.46f)
                curveTo(5.3f, 19.75f, 7.26f, 20.5f, 10f, 20.5f)
                curveToRelative(0.96f, 0f, 1.82f, -0.1f, 2.6f, -0.28f)
                curveToRelative(0.22f, 0.47f, 0.5f, 0.92f, 0.85f, 1.33f)
                curveToRelative(-1.03f, 0.3f, -2.18f, 0.45f, -3.45f, 0.45f)
                curveToRelative(-3.15f, 0f, -5.53f, -0.9f, -7.1f, -2.74f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -0.9f, -2.43f)
                verticalLineToRelative(-0.58f)
                curveTo(2f, 15f, 3.01f, 14f, 4.25f, 14f)
                horizontalLineToRelative(7.91f)
                close()
                moveTo(10f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
            }
        }.build()
        return _PersonShield24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonShield24: ImageVector? = null
