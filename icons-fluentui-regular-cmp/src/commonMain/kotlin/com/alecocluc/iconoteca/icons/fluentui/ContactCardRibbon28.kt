package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ContactCardRibbon28: ImageVector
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
                moveTo(15f, 11.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveToRelative(0.75f, 3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1.62f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0.89f, -1.5f)
                horizontalLineToRelative(-2.51f)
                close()
                moveToRelative(-11f, 7.5f)
                horizontalLineTo(18f)
                verticalLineTo(24f)
                horizontalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 21.25f)
                verticalLineTo(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4.75f, 4f)
                horizontalLineToRelative(18.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 26f, 6.75f)
                verticalLineToRelative(7.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -1.5f, -0.87f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(4.75f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(14.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                close()
                moveToRelative(17.75f, 0.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -8.98f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 8.98f)
                close()
                moveToRelative(2.4f, 0.45f)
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
                moveToRelative(-13.65f, -11.7f)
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
            }
        }.build()
        return _ContactCardRibbon28!!
    }

@Suppress("ObjectPropertyName")
private var _ContactCardRibbon28: ImageVector? = null
