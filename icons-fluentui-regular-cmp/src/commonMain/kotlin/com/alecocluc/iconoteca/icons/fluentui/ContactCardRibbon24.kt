package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ContactCardRibbon24: ImageVector
    get() {
        if (_ContactCardRibbon24 != null) {
            return _ContactCardRibbon24!!
        }
        _ContactCardRibbon24 = ImageVector.Builder(
            name = "ContactCardRibbon24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.75f, 4f)
                curveTo(20.99f, 4f, 22f, 5f, 22f, 6.25f)
                verticalLineToRelative(5.5f)
                curveToRelative(-0.45f, -0.3f, -0.96f, -0.52f, -1.5f, -0.64f)
                verticalLineTo(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 0.42f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(16f)
                verticalLineTo(20f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 20f, 2f, 19f, 2f, 17.75f)
                verticalLineTo(6.25f)
                curveTo(2f, 5.01f, 3f, 4f, 4.25f, 4f)
                horizontalLineToRelative(15.5f)
                close()
                moveToRelative(-6.5f, 9f)
                horizontalLineToRelative(2.51f)
                curveToRelative(-0.3f, 0.45f, -0.52f, 0.95f, -0.65f, 1.5f)
                horizontalLineToRelative(-1.86f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(0.1f)
                close()
                moveToRelative(-3.5f, -0.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(0.6f)
                curveToRelative(-0.17f, 1.11f, -1.1f, 1.65f, -2.5f, 1.65f)
                reflectiveCurveToRelative(-2.33f, -0.54f, -2.5f, -1.65f)
                verticalLineToRelative(-0.6f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(3.5f)
                close()
                moveTo(8f, 8.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
                moveToRelative(5.25f, 1f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineToRelative(-4.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(0.1f)
                close()
                moveToRelative(9.75f, 6f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
                moveToRelative(-6f, 3.74f)
                verticalLineToRelative(3.05f)
                curveToRelative(0f, 0.63f, 0.76f, 0.95f, 1.21f, 0.5f)
                lineToRelative(1.29f, -1.29f)
                lineToRelative(1.29f, 1.29f)
                arcToRelative(0.71f, 0.71f, 0f, false, false, 1.21f, -0.5f)
                verticalLineToRelative(-3.05f)
                arcToRelative(4.48f, 4.48f, 0f, false, true, -5f, 0f)
                close()
            }
        }.build()
        return _ContactCardRibbon24!!
    }

@Suppress("ObjectPropertyName")
private var _ContactCardRibbon24: ImageVector? = null
