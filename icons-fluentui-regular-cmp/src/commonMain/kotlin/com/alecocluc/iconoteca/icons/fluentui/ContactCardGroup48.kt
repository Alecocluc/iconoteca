package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ContactCardGroup48: ImageVector
    get() {
        if (_ContactCardGroup48 != null) {
            return _ContactCardGroup48!!
        }
        _ContactCardGroup48 = ImageVector.Builder(
            name = "ContactCardGroup48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 20f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
                moveToRelative(4.5f, 3f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                close()
                moveToRelative(6.5f, -1.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(6.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-6.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
                moveToRelative(1.25f, 4.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(6.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-6.5f)
                close()
                moveTo(10f, 26.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(28f)
                reflectiveCurveToRelative(0f, 3.5f, -5f, 3.5f)
                reflectiveCurveToRelative(-5f, -3.5f, -5f, -3.5f)
                verticalLineToRelative(-1.5f)
                close()
                moveToRelative(11.87f, 2.51f)
                curveToRelative(-0.07f, 0.29f, -0.18f, 0.63f, -0.34f, 0.99f)
                horizontalLineTo(23f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-2.84f)
                curveToRelative(0.22f, 0.45f, 0.34f, 0.96f, 0.34f, 1.5f)
                verticalLineToRelative(1.56f)
                arcToRelative(3.15f, 3.15f, 0f, false, true, -0.02f, 0.3f)
                curveToRelative(-0.02f, 0.16f, -0.05f, 0.39f, -0.11f, 0.65f)
                close()
                moveTo(4f, 14.25f)
                curveTo(4f, 10.8f, 6.8f, 8f, 10.25f, 8f)
                horizontalLineToRelative(27.5f)
                curveTo(41.2f, 8f, 44f, 10.8f, 44f, 14.25f)
                verticalLineToRelative(19.5f)
                curveTo(44f, 37.2f, 41.2f, 40f, 37.75f, 40f)
                horizontalLineToRelative(-27.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 4f, 33.75f)
                verticalLineToRelative(-19.5f)
                close()
                moveToRelative(6.25f, -3.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineToRelative(19.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineToRelative(27.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, -3.75f)
                verticalLineToRelative(-19.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineToRelative(-27.5f)
                close()
            }
        }.build()
        return _ContactCardGroup48!!
    }

@Suppress("ObjectPropertyName")
private var _ContactCardGroup48: ImageVector? = null
