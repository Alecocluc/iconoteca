package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ContactCardRibbon48: ImageVector
    get() {
        if (_ContactCardRibbon48 != null) {
            return _ContactCardRibbon48!!
        }
        _ContactCardRibbon48 = ImageVector.Builder(
            name = "ContactCardRibbon48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.25f, 8f)
                arcTo(4.25f, 4.25f, 0f, false, false, 4f, 12.25f)
                verticalLineToRelative(23.5f)
                curveTo(4f, 38.1f, 5.9f, 40f, 8.25f, 40f)
                horizontalLineTo(31f)
                verticalLineToRelative(-3.67f)
                arcToRelative(9.46f, 9.46f, 0f, false, true, -1.79f, -7.83f)
                horizontalLineToRelative(-2.96f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(3.88f)
                arcToRelative(9.53f, 9.53f, 0f, false, true, 5.32f, -4.5f)
                horizontalLineToRelative(-9.2f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(9.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0.82f, 2.2f)
                arcTo(9.55f, 9.55f, 0f, false, true, 44f, 22.75f)
                verticalLineToRelative(-10.5f)
                curveTo(44f, 9.9f, 42.1f, 8f, 39.75f, 8f)
                horizontalLineTo(8.25f)
                close()
                moveTo(19f, 20f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
                moveToRelative(-8f, 6.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(0.5f)
                reflectiveCurveToRelative(0f, 4f, -5f, 4f)
                reflectiveCurveToRelative(-5f, -4f, -5f, -4f)
                verticalLineToRelative(-0.5f)
                close()
                moveTo(38.5f, 38f)
                arcToRelative(7.48f, 7.48f, 0f, false, false, 7.5f, -7.5f)
                arcToRelative(7.47f, 7.47f, 0f, false, false, -7.5f, -7.5f)
                arcToRelative(7.49f, 7.49f, 0f, true, false, 0f, 15f)
                close()
                moveToRelative(3.59f, 1.3f)
                arcTo(9.48f, 9.48f, 0f, false, false, 44f, 38.25f)
                verticalLineToRelative(6.7f)
                curveToRelative(0f, 0.86f, -0.96f, 1.35f, -1.65f, 0.85f)
                lineTo(38.5f, 43f)
                lineToRelative(-3.85f, 2.8f)
                curveToRelative(-0.69f, 0.5f, -1.65f, 0f, -1.65f, -0.84f)
                verticalLineToRelative(-6.71f)
                arcTo(9.48f, 9.48f, 0f, false, false, 38.44f, 40f)
                horizontalLineToRelative(0.12f)
                arcToRelative(9.47f, 9.47f, 0f, false, false, 3.53f, -0.7f)
                close()
            }
        }.build()
        return _ContactCardRibbon48!!
    }

@Suppress("ObjectPropertyName")
private var _ContactCardRibbon48: ImageVector? = null
