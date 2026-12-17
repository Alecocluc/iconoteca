package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HomePerson24: ImageVector
    get() {
        if (_HomePerson24 != null) {
            return _HomePerson24!!
        }
        _HomePerson24 = ImageVector.Builder(
            name = "HomePerson24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.23f, 17f)
                curveToRelative(0.98f, 0f, 1.77f, 0.8f, 1.77f, 1.77f)
                verticalLineToRelative(0.1f)
                curveToRelative(0f, 1.56f, -1.29f, 3.13f, -4.5f, 3.13f)
                reflectiveCurveTo(13f, 20.44f, 13f, 18.87f)
                verticalLineToRelative(-0.1f)
                curveToRelative(0f, -0.98f, 0.8f, -1.77f, 1.77f, -1.77f)
                horizontalLineToRelative(5.46f)
                close()
                moveTo(10.55f, 2.53f)
                curveToRelative(0.84f, -0.7f, 2.06f, -0.7f, 2.9f, 0f)
                lineToRelative(6.75f, 5.7f)
                curveToRelative(0.5f, 0.43f, 0.8f, 1.05f, 0.8f, 1.72f)
                verticalLineToRelative(1.84f)
                curveToRelative(0f, 0.12f, -0.1f, 0.21f, -0.2f, 0.21f)
                arcToRelative(0.22f, 0.22f, 0f, false, true, -0.2f, -0.12f)
                curveToRelative(-0.26f, -0.5f, -0.64f, -0.93f, -1.1f, -1.25f)
                verticalLineToRelative(-0.68f)
                curveToRelative(0f, -0.22f, -0.1f, -0.43f, -0.27f, -0.58f)
                lineToRelative(-6.75f, -5.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.96f, 0f)
                lineToRelative(-6.75f, 5.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.27f, 0.58f)
                verticalLineToRelative(8.8f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(6.8f)
                curveToRelative(0.1f, 0.53f, 0.3f, 1.04f, 0.61f, 1.5f)
                horizontalLineTo(5.25f)
                curveTo(4.01f, 21f, 3f, 20f, 3f, 18.75f)
                verticalLineToRelative(-8.8f)
                curveToRelative(0f, -0.67f, 0.3f, -1.3f, 0.8f, -1.72f)
                lineToRelative(6.75f, -5.7f)
                close()
                moveTo(17.5f, 11f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                close()
            }
        }.build()
        return _HomePerson24!!
    }

@Suppress("ObjectPropertyName")
private var _HomePerson24: ImageVector? = null
