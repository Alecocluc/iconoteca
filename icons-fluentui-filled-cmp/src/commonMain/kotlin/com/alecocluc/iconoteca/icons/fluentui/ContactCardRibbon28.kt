package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ContactCardRibbon28: ImageVector
    get() {
        if (_ContactCardRibbon28 != null) {
            return _ContactCardRibbon28!!
        }
        _ContactCardRibbon28 = ImageVector.Builder(
            name = "ContactCardRibbon28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.75f, 4f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 6.75f)
                verticalLineToRelative(14.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.75f, 24f)
                horizontalLineTo(18f)
                verticalLineToRelative(-2.34f)
                arcToRelative(5.48f, 5.48f, 0f, false, true, -0.63f, -5.16f)
                horizontalLineToRelative(-1.62f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(5.49f, 5.49f, 0f, false, true, 7.75f, -0.74f)
                verticalLineTo(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 23.25f, 4f)
                horizontalLineTo(4.75f)
                close()
                moveTo(15f, 11.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveToRelative(-3.75f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, -3.5f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 3.5f, 0f)
                close()
                moveTo(7f, 14.5f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(0.5f)
                reflectiveCurveToRelative(-0.5f, 2.5f, -3.5f, 2.5f)
                reflectiveCurveTo(6f, 16f, 6f, 16f)
                verticalLineToRelative(-0.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(19f, 1.17f)
                arcToRelative(4.48f, 4.48f, 0f, false, true, 0f, 5.66f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, -5.66f)
                close()
                moveToRelative(-1.1f, 7.78f)
                arcToRelative(5.47f, 5.47f, 0f, false, true, -2.35f, 0.55f)
                horizontalLineToRelative(-0.1f)
                arcToRelative(5.7f, 5.7f, 0f, false, true, -2.45f, -0.6f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -1f, -0.66f)
                verticalLineToRelative(3.56f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, 1.13f, 0.55f)
                lineTo(22.5f, 25f)
                lineToRelative(2.37f, 1.85f)
                arcTo(0.7f, 0.7f, 0f, false, false, 26f, 26.3f)
                verticalLineToRelative(-3.56f)
                curveToRelative(-0.34f, 0.28f, -0.7f, 0.52f, -1.1f, 0.71f)
                close()
            }
        }.build()
        return _ContactCardRibbon28!!
    }

@Suppress("ObjectPropertyName")
private var _ContactCardRibbon28: ImageVector? = null
