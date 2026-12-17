package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ContactCardRibbon32: ImageVector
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
                moveTo(5.25f, 4f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 7.25f)
                verticalLineToRelative(17.5f)
                curveTo(2f, 26.55f, 3.46f, 28f, 5.25f, 28f)
                horizontalLineTo(19.5f)
                verticalLineToRelative(-3.9f)
                arcToRelative(6.97f, 6.97f, 0f, false, true, -0.84f, -5.1f)
                horizontalLineTo(18f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(1.44f)
                curveToRelative(0.78f, -1.35f, 2f, -2.41f, 3.46f, -3f)
                horizontalLineTo(18f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, true, 0.86f, 1.5f)
                curveToRelative(1.57f, 0.09f, 3f, 0.69f, 4.14f, 1.64f)
                verticalLineTo(7.25f)
                curveTo(30f, 5.45f, 28.54f, 4f, 26.75f, 4f)
                horizontalLineTo(5.25f)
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
                moveToRelative(22.88f, 8.14f)
                arcToRelative(6.76f, 6.76f, 0f, false, true, -4.37f, 1.61f)
                horizontalLineToRelative(-0.02f)
                arcTo(6.72f, 6.72f, 0f, false, true, 21f, 25.53f)
                verticalLineToRelative(4.52f)
                curveToRelative(0f, 0.74f, 0.81f, 1.2f, 1.44f, 0.81f)
                lineTo(25.5f, 29f)
                lineToRelative(3.06f, 1.86f)
                arcToRelative(0.95f, 0.95f, 0f, false, false, 1.44f, -0.81f)
                verticalLineToRelative(-4.52f)
                lineToRelative(-0.12f, 0.1f)
                close()
                moveToRelative(-0.71f, -1.04f)
                arcToRelative(5.53f, 5.53f, 0f, false, false, 0.83f, -7.26f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -0.83f, 7.26f)
                close()
            }
        }.build()
        return _ContactCardRibbon32!!
    }

@Suppress("ObjectPropertyName")
private var _ContactCardRibbon32: ImageVector? = null
