package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShieldBadge24: ImageVector
    get() {
        if (_ShieldBadge24 != null) {
            return _ShieldBadge24!!
        }
        _ShieldBadge24 = ImageVector.Builder(
            name = "ShieldBadge24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.75f, 5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 7.75f)
                verticalLineToRelative(4.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.75f, 15f)
                horizontalLineTo(11f)
                verticalLineToRelative(-1.5f)
                horizontalLineTo(4.75f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineToRelative(-4.5f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(12.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(1.33f)
                curveToRelative(0.46f, 0.55f, 1f, 0.9f, 1.5f, 1.13f)
                verticalLineTo(7.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 17.25f, 5f)
                horizontalLineTo(4.75f)
                close()
                moveTo(17f, 9.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.61f, 0.32f)
                horizontalLineToRelative(-0.01f)
                arcToRelative(5.64f, 5.64f, 0f, false, true, -0.96f, 0.95f)
                curveToRelative(-0.65f, 0.51f, -1.56f, 0.98f, -2.67f, 0.98f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(15f)
                curveToRelative(0f, 1.64f, 0.44f, 2.95f, 1.3f, 3.98f)
                arcToRelative(7.98f, 7.98f, 0f, false, false, 3.44f, 2.22f)
                curveToRelative(0.17f, 0.07f, 0.35f, 0.07f, 0.52f, 0f)
                curveToRelative(1.4f, -0.52f, 2.6f, -1.2f, 3.44f, -2.22f)
                arcTo(5.97f, 5.97f, 0f, false, false, 22f, 15f)
                verticalLineToRelative(-2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                arcToRelative(4.37f, 4.37f, 0f, false, true, -2.67f, -0.97f)
                arcToRelative(5.64f, 5.64f, 0f, false, true, -0.96f, -0.95f)
                verticalLineToRelative(-0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.62f, -0.32f)
                close()
                moveToRelative(-0.67f, 2.47f)
                curveToRelative(0.26f, -0.2f, 0.49f, -0.4f, 0.67f, -0.59f)
                arcToRelative(6.02f, 6.02f, 0f, false, false, 3.5f, 1.81f)
                verticalLineTo(15f)
                curveToRelative(0f, 1.36f, -0.35f, 2.3f, -0.95f, 3.02f)
                arcTo(6.22f, 6.22f, 0f, false, true, 17f, 19.7f)
                arcToRelative(6.22f, 6.22f, 0f, false, true, -2.55f, -1.68f)
                arcTo(4.48f, 4.48f, 0f, false, true, 13.5f, 15f)
                verticalLineToRelative(-2.05f)
                curveToRelative(1.2f, -0.17f, 2.16f, -0.71f, 2.83f, -1.23f)
                close()
                moveToRelative(0.06f, -2.15f)
                close()
            }
        }.build()
        return _ShieldBadge24!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldBadge24: ImageVector? = null
