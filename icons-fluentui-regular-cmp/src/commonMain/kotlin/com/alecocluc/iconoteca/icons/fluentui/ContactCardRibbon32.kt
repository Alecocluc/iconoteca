package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ContactCardRibbon32: ImageVector
    get() {
        if (_ContactCardRibbon32 != null) {
            return _ContactCardRibbon32!!
        }
        _ContactCardRibbon32 = ImageVector.Builder(
            name = "ContactCardRibbon32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 13f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, true, 0.86f, 1.5f)
                arcToRelative(7.1f, 7.1f, 0f, false, false, -2.96f, 0.5f)
                horizontalLineTo(18f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(11f, -5.75f)
                verticalLineToRelative(6.71f)
                arcToRelative(7f, 7f, 0f, false, true, 2f, 1.18f)
                verticalLineTo(7.25f)
                curveTo(30f, 5.45f, 28.54f, 4f, 26.75f, 4f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 7.25f)
                verticalLineToRelative(17.5f)
                curveTo(2f, 26.55f, 3.46f, 28f, 5.25f, 28f)
                horizontalLineTo(19.5f)
                verticalLineToRelative(-2f)
                horizontalLineTo(5.25f)
                curveTo(4.56f, 26f, 4f, 25.44f, 4f, 24.75f)
                verticalLineTo(7.25f)
                curveTo(4f, 6.56f, 4.56f, 6f, 5.25f, 6f)
                horizontalLineToRelative(21.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                close()
                moveTo(18f, 17f)
                horizontalLineToRelative(1.44f)
                arcToRelative(6.95f, 6.95f, 0f, false, false, -0.78f, 2f)
                horizontalLineTo(18f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                close()
                moveToRelative(3.26f, 0f)
                arcToRelative(5.49f, 5.49f, 0f, false, false, 4.24f, 9f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, 4.5f, -8.66f)
                arcTo(5.53f, 5.53f, 0f, false, false, 25.5f, 15f)
                curveToRelative(-1.7f, 0f, -3.23f, 0.78f, -4.24f, 2f)
                close()
                moveToRelative(1.24f, 9.55f)
                arcToRelative(6.74f, 6.74f, 0f, false, true, -1.5f, -1.02f)
                verticalLineToRelative(4.52f)
                curveToRelative(0f, 0.74f, 0.81f, 1.2f, 1.44f, 0.81f)
                lineTo(25.5f, 29f)
                lineToRelative(3.06f, 1.86f)
                arcToRelative(0.95f, 0.95f, 0f, false, false, 1.44f, -0.81f)
                verticalLineToRelative(-4.52f)
                arcToRelative(6.62f, 6.62f, 0f, false, true, -1.5f, 1.02f)
                curveToRelative(-0.9f, 0.45f, -1.92f, 0.7f, -2.99f, 0.7f)
                horizontalLineToRelative(-0.02f)
                arcToRelative(6.72f, 6.72f, 0f, false, true, -2.99f, -0.7f)
                close()
                moveTo(13f, 13f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(-6f, 4.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                curveToRelative(0f, 0f, 0f, 3.5f, -4f, 3.5f)
                reflectiveCurveToRelative(-4f, -3.5f, -4f, -3.5f)
                close()
            }
        }.build()
        return _ContactCardRibbon32!!
    }

@Suppress("ObjectPropertyName")
private var _ContactCardRibbon32: ImageVector? = null
