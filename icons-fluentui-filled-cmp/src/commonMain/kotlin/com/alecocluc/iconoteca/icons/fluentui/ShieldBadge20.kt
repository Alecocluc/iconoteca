package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShieldBadge20: ImageVector
    get() {
        if (_ShieldBadge20 != null) {
            return _ShieldBadge20!!
        }
        _ShieldBadge20 = ImageVector.Builder(
            name = "ShieldBadge20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6f)
                verticalLineTo(9f)
                curveToRelative(3.23f, 0f, 3.75f, -0.83f, 4.11f, -1.43f)
                curveToRelative(0.2f, -0.32f, 0.36f, -0.57f, 0.89f, -0.57f)
                reflectiveCurveToRelative(0.69f, 0.25f, 0.89f, 0.57f)
                curveToRelative(0.2f, 0.32f, 0.43f, 0.7f, 1.11f, 1f)
                verticalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4f)
                close()
                moveToRelative(10.53f, 3.83f)
                verticalLineToRelative(0.02f)
                arcToRelative(1.63f, 1.63f, 0f, false, true, -0.45f, 0.5f)
                curveToRelative(-0.4f, 0.3f, -1.17f, 0.65f, -2.58f, 0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 1.03f, 0.13f, 2.14f, 0.7f, 3.12f)
                curveToRelative(0.56f, 1f, 1.55f, 1.82f, 3.14f, 2.35f)
                curveToRelative(0.1f, 0.04f, 0.22f, 0.04f, 0.32f, 0f)
                arcToRelative(5.35f, 5.35f, 0f, false, false, 3.15f, -2.35f)
                curveToRelative(0.56f, -0.98f, 0.69f, -2.09f, 0.69f, -3.12f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                curveToRelative(-1.41f, 0f, -2.18f, -0.35f, -2.57f, -0.65f)
                arcToRelative(1.63f, 1.63f, 0f, false, true, -0.46f, -0.52f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.94f, 0f)
                close()
                moveToRelative(0.94f, 0f)
                verticalLineToRelative(0.01f)
                close()
                moveToRelative(-0.94f, 0f)
                verticalLineToRelative(0.01f)
                close()
            }
        }.build()
        return _ShieldBadge20!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldBadge20: ImageVector? = null
